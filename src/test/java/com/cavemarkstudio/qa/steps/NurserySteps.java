package com.cavemarkstudio.qa.steps;

import com.cavemarkstudio.qa.support.Browser;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class NurserySteps {

    private final Browser browser;

    public NurserySteps(Browser browser) {
        this.browser = browser;
    }

    @Then("the section {string} has {int} items {string}")
    public void sectionItems(String section, int count, String element) {
        browser.visible(By.id(section));
        assertEquals(count, browser.driver().findElements(By.cssSelector("#" + section + " " + element)).size());
    }

    @Then("the section {string} is on the screen")
    public void sectionOnScreen(String section) {
        browser.until("Section is not on the screen: " + section, () -> Boolean.TRUE.equals(browser.js(
                "const r=document.getElementById(arguments[0]).getBoundingClientRect();"
                        + "return r.top < innerHeight * 0.6 && r.bottom > innerHeight * 0.2", section)));
    }

    @When("I fill in the nursery form with made-up data")
    public void fillIn() {
        browser.type(By.name("name"), "Marek Przykładowy");
        browser.type(By.name("phone"), "000 000 000");
        browser.type(By.name("email"), "marek@example.com");
        new Select(browser.visible(By.name("age"))).selectByIndex(2);
        browser.type(By.name("message"), "Wiadomość testowa");
        browser.click(By.name("consent"));
    }

    @Then("the nursery form is not accepted")
    public void notAccepted() {
        assertFalse(browser.pageText().contains("To demo: wiadomość nie została wysłana"),
                "Empty form without consent was accepted");
    }
}
