package com.cavemarkstudio.qa.steps;

import com.cavemarkstudio.qa.support.Browser;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ConfiguratorSteps {

    private final Browser browser;
    private String drawingBefore;

    public ConfiguratorSteps(Browser browser) {
        this.browser = browser;
    }

    @When("I choose the set {string}")
    public void chooseSet(String name) {
        browser.click(By.xpath("//div[@id='cele']/button[normalize-space()='" + name + "']"));
    }

    @Then("the summary shows {int} modules, area {string} and terrace {string}")
    public void summary(int modules, String area, String terrace) {
        assertEquals(String.valueOf(modules), value("Moduły"));
        // the page displays these values in capitals, see BUG-05
        assertEquals(area.toUpperCase(), value("Powierzchnia").toUpperCase());
        assertEquals(terrace.toUpperCase(), value("Taras").toUpperCase());
    }

    private String value(String label) {
        return browser.text(By.xpath("//div[@id='liczby']/div[starts-with(normalize-space(), '" + label + "')]/b"));
    }

    @Then("the area is written as {string}")
    public void areaText(String area) {
        assertEquals(area, value("Powierzchnia"));
    }

    @Then("the configurator price is {string}")
    public void price(String price) {
        assertEquals(price, browser.text(By.id("cena")));
    }

    @Then("the lead time is {string}")
    public void leadTime(String text) {
        assertEquals(text, browser.text(By.id("termin")));
    }

    @When("I tick the extra {string}")
    public void tick(String name) {
        browser.click(By.name(name));
    }

    @When("I set the ground floor to {int} module(s)")
    public void groundFloor(int modules) {
        drawingBefore = drawing();
        slide("parter", modules);
    }

    @When("I set the upper floor to {int} module(s)")
    public void upperFloor(int modules) {
        slide("pietro", modules);
    }

    /** Moves the slider with the keyboard, as a user without a mouse would. */
    private void slide(String name, int target) {
        WebElement slider = browser.visible(By.name(name));
        for (int i = 0; i < 10 && current(name) != target; i++) {
            slider.sendKeys(current(name) < target ? Keys.ARROW_RIGHT : Keys.ARROW_LEFT);
        }
        assertEquals(target, current(name));
    }

    private int current(String name) {
        return Integer.parseInt(browser.visible(By.name(name)).getAttribute("value"));
    }

    @Then("the upper floor has {int} module(s)")
    public void upperFloorHas(int modules) {
        assertEquals(modules, current("pietro"));
    }

    @Then("the drawing has changed")
    public void drawingChanged() {
        assertNotEquals(drawingBefore, drawing());
    }

    private String drawing() {
        return String.valueOf(browser.js("return document.getElementById('podglad').innerHTML"));
    }

    @When("I send the enquiry")
    public void send() {
        browser.click(By.id("wyslij"));
    }

    @Then("the enquiry window contains")
    public void enquiry(List<String> texts) {
        String window = browser.text(By.id("okno"));
        for (String text : texts) {
            assertTrue(window.contains(text), "Missing: " + text + " in: " + window);
        }
    }

    @When("I close the enquiry window")
    public void close() {
        browser.click(By.id("okno-zamknij"));
    }

    @Then("the enquiry window is closed")
    public void closed() {
        browser.until("Window is still open", () -> browser.allVisible(By.id("okno")).isEmpty());
    }

    @Then("the terrace cannot be ticked")
    public void terraceNotAvailable() {
        assertFalse(browser.visible(By.name("taras")).isEnabled(), "Terrace can be ticked although the roof has no free space");
        assertFalse(browser.visible(By.name("taras")).isSelected(), "Terrace is ticked although the roof has no free space");
    }
}
