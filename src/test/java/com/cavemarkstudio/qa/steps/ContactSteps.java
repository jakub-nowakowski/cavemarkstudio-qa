package com.cavemarkstudio.qa.steps;

import com.cavemarkstudio.qa.support.Browser;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Steps for the demo-first offer pages, the contact blocks, the contact form and the Instagram link. */
public class ContactSteps {

    private final Browser browser;

    public ContactSteps(Browser browser) {
        this.browser = browser;
    }

    private String absolute(String path) {
        return path.startsWith("http") ? path : Browser.BASE_URL + path;
    }

    @Then("I see {string} above the demo button {string} leading to {string}")
    public void demoStart(String heading, String label, String demo) {
        WebElement box = browser.visible(By.cssSelector(".demo-start"));
        assertEquals(heading, Browser.clean(box.findElement(By.cssSelector(".demo-start__napis")).getText()));
        WebElement button = box.findElement(By.cssSelector("a.przycisk--duzy"));
        assertEquals(label, Browser.clean(button.getText()));
        assertEquals(absolute(demo), button.getAttribute("href"));
    }

    @Then("the demo button is visible without scrolling")
    public void demoAboveFold() {
        Object bottom = browser.js("return document.querySelector('.demo-start a.przycisk--duzy').getBoundingClientRect().bottom <= window.innerHeight;");
        assertEquals(Boolean.TRUE, bottom, "The demo button is below the first screen");
    }

    @Then("the details are hidden until I choose {string}")
    public void detailsHidden(String label) {
        assertEquals(Boolean.FALSE, browser.js("return document.getElementById('wiecej').open;"));
        browser.click(By.cssSelector(".demo-start__wiecej"));
        browser.until("details did not open", () -> Boolean.TRUE.equals(browser.js("return document.getElementById('wiecej').open;")));
        assertTrue(Browser.clean(browser.text(By.cssSelector(".demo-start__wiecej"))).startsWith(label));
    }

    @Then("I see the question {string} with the address hello@cavemarkstudio.com")
    public void question(String question) {
        WebElement block = browser.visible(By.cssSelector(".kontakt-blok"));
        assertTrue(Browser.clean(block.getText()).contains(question), "Missing question: " + block.getText());
        assertEquals("mailto:hello@cavemarkstudio.com", block.findElement(By.cssSelector("a[href^='mailto:']")).getAttribute("href"));
    }

    @Then("the {string} button leads to {string}")
    public void contactButton(String label, String path) {
        WebElement button = browser.visible(By.cssSelector(".kontakt-blok a.przycisk"));
        assertTrue(Browser.clean(button.getText()).startsWith(label));
        assertEquals(absolute(path), button.getAttribute("href"));
    }

    @Then("the demo bar and the pinned button both lead to {string}")
    public void demoContact(String path) {
        WebElement bar = browser.visible(By.cssSelector(".demo-pasek a.demo-kontakt-link, [data-demo-pasek] a.demo-kontakt-link"));
        assertEquals(absolute(path), bar.getAttribute("href"));
        WebElement pin = browser.visible(By.cssSelector(".demo-przypinka a"));
        assertEquals(absolute(path), pin.getAttribute("href"));
    }

    @Then("the topic {string} is selected")
    public void topicSelected(String topic) {
        assertEquals(topic, new Select(browser.visible(By.id("f-temat"))).getFirstSelectedOption().getText());
    }

    @When("I send the empty contact form")
    public void sendEmpty() {
        browser.js("window.__wyslano = false; var f = window.fetch; window.fetch = function () { window.__wyslano = true; return f.apply(this, arguments); };");
        browser.click(By.id("f-wyslij"));
    }

    @Then("the form says {string} and nothing is sent")
    public void formError(String message) {
        assertEquals(message, Browser.clean(browser.text(By.id("f-blad"))));
        assertEquals(Boolean.FALSE, browser.js("return window.__wyslano;"));
        assertEquals("true", browser.visible(By.id("f-imie")).getAttribute("aria-invalid"));
    }

    @Then("the header has an Instagram link to {string} that opens in a new tab")
    public void instagram(String url) {
        WebElement link = browser.visible(By.cssSelector("header a.ig-link"));
        assertEquals(url, link.getAttribute("href"));
        assertEquals("_blank", link.getAttribute("target"));
        assertFalse(link.getAttribute("aria-label").isBlank());
    }

    @Then("the header has a {string} button leading to {string}")
    public void headerContact(String label, String path) {
        WebElement link = browser.visible(By.cssSelector("header a.kontakt-link"));
        assertEquals(label, Browser.clean(link.getText()));
        assertEquals(absolute(path), link.getAttribute("href"));
    }

    @Then("no link on the page leads to {string}")
    public void noLink(String path) {
        browser.visible(By.tagName("footer"));
        assertTrue(browser.driver().findElements(By.cssSelector("a[href*='" + path + "']")).isEmpty(), "Found a link to " + path);
    }

    @Then("the home page has the sections {string}")
    public void homeSections(String headings) {
        for (String h : headings.split(", (?=[A-ZŻŹĆŃÓŁŚ])")) {
            browser.visible(By.xpath("//main//h2[normalize-space()=\"" + h.trim() + "\"]"));
        }
    }

    @Then("the home page contact section has the contact form")
    public void homeForm() {
        browser.visible(By.cssSelector("#kontakt form#formularz"));
        assertEquals("mailto:hello@cavemarkstudio.com", browser.visible(By.cssSelector("#kontakt a[href^='mailto:']")).getAttribute("href"));
    }

    @Then("the page does not contain the word {string}")
    public void noWord(String word) {
        browser.visible(By.tagName("body"));
        Object html = browser.js("return document.documentElement.outerHTML.toLowerCase();");
        assertFalse(String.valueOf(html).contains(word), "The page still contains: " + word);
    }
}
