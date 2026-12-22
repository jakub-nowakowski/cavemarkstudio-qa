package com.cavemarkstudio.qa.steps;

import com.cavemarkstudio.qa.support.Browser;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RumianekSteps {

    private final Browser browser;
    private String app;

    public RumianekSteps(Browser browser) {
        this.browser = browser;
    }

    @Given("I open the app demo for the first time")
    public void firstStart() {
        browser.usePhone();
        browser.open("/aplikacja/");
        app = browser.visible(By.cssSelector("a[href*='rumianek-demo']")).getAttribute("href");
        browser.open(app);
    }

    @Given("I am a returning user of the app")
    public void returningUser() {
        firstStart();
        browser.clickText("Pomiń");
        browser.clickText("Tylko niezbędne");
        privacyGone();
    }

    @When("I open the app screen {string}")
    public void screen(String path) {
        browser.open(app + "#" + path);
    }

    @When("I search the app for {string}")
    public void search(String phrase) {
        browser.type(By.cssSelector("input[type='search']"), phrase);
    }

    @When("I press the app button {string}")
    public void press(String label) {
        browser.click(By.cssSelector("button[aria-label='" + label + "']"));
    }

    @When("I switch on {string}")
    public void switchOn(String name) {
        browser.click(By.xpath("//button[@role='switch'][contains(., '" + name + "') or contains(@aria-label, '" + name + "')]"));
    }

    @Then("the app uses large text and high contrast")
    public void accessibility() {
        browser.until("Display settings were lost", () -> {
            String classes = String.valueOf(browser.js("return document.documentElement.className"));
            return classes.contains("large-text") && classes.contains("high-contrast");
        });
    }

    @Then("the privacy question is gone")
    public void privacyGone() {
        browser.until("Privacy question is still visible",
                () -> browser.allVisible(By.cssSelector("[role='dialog']")).isEmpty());
    }

    @Then("there is no direct link to the number 112")
    public void noDirectCall() {
        assertTrue(browser.pageText().contains("112"));
        assertEquals(0, browser.driver().findElements(By.cssSelector("a[href='tel:112']")).size());
    }
}
