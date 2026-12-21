package com.cavemarkstudio.qa.steps;

import com.cavemarkstudio.qa.support.Browser;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Steps for the e-books page and the animated hand print on the home page. */
public class EbookSteps {

    private final Browser browser;

    public EbookSteps(Browser browser) {
        this.browser = browser;
    }

    @Then("the buy button for {string} says {string} and leads to {string}")
    public void buyButton(String title, String label, String url) {
        WebElement card = browser.visible(By.xpath("//article[.//h3[normalize-space()='" + title + "']]"));
        WebElement link = card.findElement(By.cssSelector("a[href*='naffy.io']"));
        assertEquals(label, Browser.clean(link.getText()));
        assertEquals(url, link.getAttribute("href"));
        assertEquals("_blank", link.getAttribute("target"));
    }

    @Then("the set button says {string} and leads to {string}")
    public void setButton(String label, String url) {
        WebElement link = browser.visible(By.cssSelector(".komplet-pasek a"));
        assertEquals(label, Browser.clean(link.getText()));
        assertEquals(url, link.getAttribute("href"));
    }

    @When("I open the preview of {string}")
    public void openPreview(String title) {
        browser.click(By.cssSelector("button[data-podglad][data-tytul='" + title + "']"));
        browser.visible(By.id("podglad"));
    }

    @When("I go to the next preview page {int} time(s)")
    public void nextPage(int times) {
        for (int i = 0; i < times; i++) {
            browser.click(By.id("podglad-dalej"));
        }
    }

    @Then("the preview shows page {int} of {int} with a loaded picture")
    public void previewPage(int page, int all) {
        String expected = "Strona " + page + " z " + all + " w podglądzie";
        browser.until("Preview counter is not: " + expected, () -> browser.text(By.id("podglad-licznik")).equals(expected));
        browser.until("Preview picture of page " + page + " did not load", () -> Boolean.TRUE.equals(browser.js(
                "var i = document.getElementById('podglad-obraz'); return i.complete && i.naturalWidth > 0 && i.src.endsWith('-' + arguments[0] + '.webp');",
                page)));
    }

    @Then("the preview ends with the buy button {string} leading to {string}")
    public void previewEnd(String label, String url) {
        browser.visible(By.id("podglad-koniec"));
        WebElement link = browser.visible(By.id("podglad-kup"));
        assertEquals(label, Browser.clean(link.getText()));
        assertEquals(url, link.getAttribute("href"));
    }

    @When("I scroll to the hand print on the cave wall")
    public void scrollToHand() {
        browser.js("document.querySelector('.scena__dlon').scrollIntoView({block: 'center'});");
    }

    @Then("the hand print on the cave wall lights up")
    public void handLightsUp() {
        browser.until("The hand print did not light up", () -> {
            Object p = browser.js("return parseFloat(getComputedStyle(document.getElementById('scena')).getPropertyValue('--p')) || 0;");
            return ((Number) p).doubleValue() > 0.5;
        });
    }
}
