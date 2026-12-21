package com.cavemarkstudio.qa.support;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URI;
import java.time.Duration;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.BooleanSupplier;
import java.util.logging.Level;

/** One clean Chrome per scenario. Browsers are reused between scenarios, their data is not. Injected by PicoContainer. */
public class Browser {

    public static final String BASE_URL =
            System.getProperty("baseUrl", "https://cavemarkstudio.com").replaceFirst("/+$", "");

    private static final Queue<ChromeDriver> POOL = new ConcurrentLinkedQueue<>();
    private static final Set<ChromeDriver> ALL = ConcurrentHashMap.newKeySet();

    private final Set<String> origins = new HashSet<>();
    private ChromeDriver driver;

    /** A clean browser for this scenario, taken from the pool or started when the pool is empty. */
    public ChromeDriver driver() {
        if (driver == null) {
            driver = POOL.poll();
            if (driver == null) {
                driver = start();
            }
        }
        return driver;
    }

    private static ChromeDriver start() {
        synchronized (POOL) { // one start at a time: parallel starts make Chrome fail
            ChromeOptions options = new ChromeOptions();
            if (Boolean.parseBoolean(System.getProperty("headless", "true"))) {
                options.addArguments("--headless=new");
            }
            options.addArguments("--window-size=1440,1000", "--lang=pl-PL", "--disable-search-engine-choice-screen");
            LoggingPreferences logs = new LoggingPreferences();
            logs.enable(LogType.BROWSER, Level.SEVERE);
            options.setCapability("goog:loggingPrefs", logs);
            ChromeDriver started = new ChromeDriver(options);
            started.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
            ALL.add(started);
            identify(started);
            return started;
        }
    }

    /** The hosting rejects "HeadlessChrome"; the suffix keeps test traffic recognisable in server logs. */
    private static void identify(ChromeDriver chrome) {
        String agent = String.valueOf(chrome.executeScript("return navigator.userAgent"))
                .replace("HeadlessChrome", "Chrome").replace(" CaveMarkQA/1.0", "") + " CaveMarkQA/1.0";
        chrome.executeCdpCommand("Network.setUserAgentOverride", Map.of("userAgent", agent));
    }

    public boolean started() {
        return driver != null;
    }

    /**
     * Gives the browser back as good as new: a new tab (empty sessionStorage, no phone emulation),
     * no cookies, no saved data of any visited site. If cleaning fails, the browser is thrown away.
     */
    public void release() {
        ChromeDriver used = driver;
        driver = null;
        if (used == null) {
            return;
        }
        try {
            String old = used.getWindowHandle();
            for (String origin : origins) {
                used.executeCdpCommand("Storage.clearDataForOrigin", Map.of("origin", origin, "storageTypes", "all"));
            }
            used.executeCdpCommand("Network.clearBrowserCookies", Map.of());
            used.switchTo().newWindow(WindowType.TAB);
            String fresh = used.getWindowHandle();
            used.switchTo().window(old).close();
            used.switchTo().window(fresh);
            used.manage().logs().get(LogType.BROWSER);
            identify(used);
            POOL.add(used);
        } catch (WebDriverException broken) {
            ALL.remove(used);
            used.quit();
        }
    }

    public static void quitAll() {
        ALL.parallelStream().forEach(ChromeDriver::quit);
        ALL.clear();
        POOL.clear();
    }

    public void open(String path) {
        String url = path.startsWith("http") ? path : BASE_URL + path;
        URI address = URI.create(url);
        origins.add(address.getScheme() + "://" + address.getAuthority());
        driver().get(url);
    }

    /** Phone-sized viewport with touch, applied before the page loads. */
    public void usePhone() {
        usePhone(390);
    }

    /** Same, for a phone of the given width. */
    public void usePhone(int width) {
        driver().executeCdpCommand("Emulation.setDeviceMetricsOverride",
                Map.of("width", width, "height", 844, "deviceScaleFactor", 1, "mobile", true));
        driver().executeCdpCommand("Emulation.setTouchEmulationEnabled", Map.of("enabled", true));
    }

    public Object js(String script, Object... args) {
        return driver().executeScript(script, args);
    }

    /** Waits until the condition holds; fails with the given message after 15 seconds. */
    public void until(String message, BooleanSupplier condition) {
        new WebDriverWait(driver(), Duration.ofSeconds(15))
                .ignoring(StaleElementReferenceException.class)
                .withMessage(message)
                .until(d -> condition.getAsBoolean());
    }

    public WebElement visible(By locator) {
        return new WebDriverWait(driver(), Duration.ofSeconds(15))
                .ignoring(StaleElementReferenceException.class)
                .withMessage("Not visible: " + locator)
                .until(d -> d.findElements(locator).stream().filter(WebElement::isDisplayed).findFirst().orElse(null));
    }

    public List<WebElement> allVisible(By locator) {
        return driver().findElements(locator).stream().filter(WebElement::isDisplayed).toList();
    }

    /** Scrolls to the element, waits until nothing covers it, then clicks like a user. */
    public void click(By locator) {
        WebElement element = visible(locator);
        js("arguments[0].scrollIntoView({block:'center',behavior:'instant'})", element);
        until("Covered by another element: " + locator, () -> Boolean.TRUE.equals(js(
                "const r=arguments[0].getBoundingClientRect(),e=document.elementFromPoint(r.x+r.width/2,r.y+r.height/2);"
                        + "return !!e&&(e===arguments[0]||arguments[0].contains(e))", element)));
        element.click();
    }

    public void clickText(String text) {
        click(byText(text));
    }

    /** Link, button or tab whose visible text contains the given words. */
    public static By byText(String text) {
        return By.xpath("//*[self::a or self::button][contains(normalize-space(.), \"" + text + "\")]");
    }

    public void type(By locator, String value) {
        WebElement field = visible(locator);
        js("arguments[0].scrollIntoView({block:'center',behavior:'instant'})", field);
        field.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        field.sendKeys(value);
    }

    /** Visible text with non-breaking spaces turned into ordinary ones. */
    public String text(By locator) {
        return clean(visible(locator).getText());
    }

    public String pageText() {
        return clean(driver().findElement(By.tagName("body")).getText());
    }

    /** Ignores letter case, because styles may display text in capitals. */
    public void sees(String expected) {
        String text = expected.toLowerCase(Locale.ROOT);
        until("Text not on page: " + expected, () -> pageText().toLowerCase(Locale.ROOT).contains(text));
    }

    public static String clean(String text) {
        return text.replace('\u00a0', ' ').replace('\u202f', ' ').trim();
    }

    public List<String> consoleErrors() {
        return driver().manage().logs().get(LogType.BROWSER).getAll().stream().map(e -> e.getMessage()).toList();
    }

}
