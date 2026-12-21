package com.cavemarkstudio.qa.steps;

import com.cavemarkstudio.qa.support.Browser;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.net.URI;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Steps shared by all products and steps for the website itself. */
public class WebsiteSteps {

    private static final By MENU = By.id("menu");

    private final Browser browser;

    public WebsiteSteps(Browser browser) {
        this.browser = browser;
    }

    @Given("I use a phone")
    public void usePhone() {
        browser.usePhone();
    }

    @Given("I open {string}")
    public void open(String path) {
        browser.open(path);
    }

    @When("I refresh the page")
    public void refresh() {
        browser.driver().navigate().refresh();
    }

    @When("I click {string}")
    public void click(String text) {
        browser.clickText(text);
    }

    @Then("I see {string}")
    public void see(String text) {
        browser.sees(text);
    }

    @Then("I do not see {string}")
    public void doNotSee(String text) {
        assertFalse(browser.pageText().contains(text), "Unexpected text: " + text);
    }

    @Then("the main heading contains {string}")
    public void mainHeading(String text) {
        browser.until("Main heading does not contain: " + text, () -> browser.text(By.tagName("h1")).contains(text));
    }

    @Then("the address path is {string}")
    public void addressPath(String path) {
        browser.until("Expected address " + path, () -> currentPath().equals(path));
    }

    /** For actions that must NOT lead anywhere: gives a wrong redirect time to happen. */
    @Then("the address path stays {string}")
    public void addressPathStays(String path) throws InterruptedException {
        Thread.sleep(1500);
        assertEquals(path, currentPath());
    }

    private String currentPath() {
        return URI.create(browser.driver().getCurrentUrl()).getPath();
    }

    @Then("all images on the page are loaded")
    public void imagesLoaded() {
        browser.js("document.querySelectorAll('img').forEach(i => i.loading = 'eager')");
        browser.until("Images still loading", () -> Boolean.TRUE.equals(
                browser.js("return [...document.images].every(i => i.complete)")));
        assertEquals(List.of(), browser.js(
                "return [...document.images].filter(i => !i.naturalWidth).map(i => i.getAttribute('src'))"), "Broken images");
    }

    @Then("the browser console has no errors")
    public void noConsoleErrors() {
        assertEquals(List.of(), browser.consoleErrors());
    }

    @When("I choose {string} in the main menu")
    public void chooseInMenu(String item) {
        browser.click(By.xpath("//ul[@id='menu']//a[normalize-space()='" + item + "']"));
    }

    @Then("{string} is marked as the current menu item")
    public void currentItem(String item) {
        assertEquals(item, browser.text(By.cssSelector("#menu a[aria-current='page']")));
    }

    @When("I open the offer tile {string}")
    public void openTile(String tile) {
        browser.click(By.xpath("//section[@id='realizacje']//a[.//h3[normalize-space()='" + tile + "']]"));
    }

    @Then("all {int} portfolio tiles say {string}")
    public void portfolioBadges(int count, String badge) {
        List<WebElement> tiles = browser.driver().findElements(By.cssSelector("#realizacje a.kafel"));
        assertEquals(count, tiles.size());
        for (WebElement tile : tiles) {
            assertEquals(badge, Browser.clean(tile.findElement(By.cssSelector(".kafel__znacznik")).getAttribute("textContent")));
        }
    }

    @Then("the portfolio tile {string} opens {string} in a new tab")
    public void externalTile(String tile, String url) {
        WebElement link = browser.visible(By.xpath("//section[@id='realizacje']//a[.//h3[normalize-space()='" + tile + "']]"));
        assertEquals(url, link.getAttribute("href"));
        assertEquals("_blank", link.getAttribute("target"));
    }

    @Then("the contact section and the footer link to the same e-mail address")
    public void sameContact() {
        String contact = browser.visible(By.cssSelector("#kontakt a[href^='mailto:']")).getAttribute("href");
        String footer = browser.visible(By.cssSelector("footer a[href^='mailto:']")).getAttribute("href");
        assertEquals(contact, footer);
    }

    @Then("every internal link on these pages answers with status 200")
    public void internalLinks(List<String> pages) throws InterruptedException {
        Set<String> links = new TreeSet<>();
        for (String page : pages) {
            browser.open(page);
            browser.visible(By.tagName("footer"));
            for (WebElement a : browser.driver().findElements(By.cssSelector("a[href]"))) {
                String href = a.getAttribute("href");
                if (href != null && href.startsWith(Browser.BASE_URL + "/")) {
                    links.add(href.replaceFirst("#.*$", ""));
                }
            }
        }
        assertTrue(links.size() > 10, "Too few links found: " + links);
        StringBuilder broken = new StringBuilder();
        for (String link : links) {
            int status = status(link);
            if (status != 200) {
                broken.append(status).append(' ').append(link).append('\n');
            }
        }
        assertEquals("", broken.toString(), "Broken links");
    }

    @Then("the server answers {string} with status {int}")
    public void serverStatus(String path, int expected) throws InterruptedException {
        assertEquals(expected, status(Browser.BASE_URL + path));
    }

    /** Asks from inside the open page, so the request uses the browser's own certificates. */
    private int status(String url) throws InterruptedException {
        Thread.sleep(250); // be gentle to shared hosting
        Object status = browser.driver().executeAsyncScript(
                "const done = arguments[arguments.length - 1];"
                        + "fetch(arguments[0], {cache: 'no-store'}).then(r => done(r.status), () => done(0));", url);
        return ((Number) status).intValue();
    }

    @When("I tap the menu button")
    public void tapMenu() {
        browser.click(By.cssSelector(".menu-przycisk"));
    }

    @Then("the main menu is hidden")
    public void menuHidden() {
        browser.until("Menu should be hidden", () -> !browser.driver().findElement(MENU).isDisplayed());
    }

    @Then("the main menu is visible")
    public void menuVisible() {
        browser.visible(MENU);
    }

    @Given("I use a phone {int} pixels wide")
    public void usePhoneOfWidth(int width) {
        browser.usePhone(width);
    }

    /** The layout viewport grows with overflowing content on phones, so compare with the real screen width. */
    @Then("the menu button and the page fit in {int} pixels")
    public void headerFits(int width) {
        browser.visible(By.cssSelector(".menu-przycisk"));
        long right = ((Number) browser.js("return Math.ceil(document.querySelector('.menu-przycisk').getBoundingClientRect().right)")).longValue();
        long page = ((Number) browser.js("return document.documentElement.scrollWidth")).longValue();
        assertTrue(right <= width, "menu button ends at " + right + " px");
        assertTrue(page <= width, "page is " + page + " px wide");
    }

    @Then("the page does not scroll sideways")
    public void noSidewaysScroll() {
        browser.visible(By.tagName("h1"));
        long page = ((Number) browser.js("return document.documentElement.scrollWidth")).longValue();
        assertTrue(page <= 390, "Page is " + page + " px wide on a 390 px screen");
    }

    @Then("the page title does not contain {string}")
    public void titleWithout(String text) {
        assertFalse(browser.driver().getTitle().contains(text));
    }
}
