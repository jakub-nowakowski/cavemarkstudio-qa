package com.cavemarkstudio.qa.steps;

import com.cavemarkstudio.qa.support.Browser;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class KlikaSteps {

    private static final By POSTS = By.cssSelector("#wpisy article");
    private static final String FIRST_POST = "#wpisy article:first-child ";

    private final Browser browser;

    public KlikaSteps(Browser browser) {
        this.browser = browser;
    }

    @Given("I joined Klika as {string}")
    public void join(String nick) {
        browser.open("/demo/klika/");
        enterCode("7B-LODZ");
        createProfile(nick);
        browser.visible(By.id("e-tablica"));
        browser.until("Profile screen is still open",
                () -> browser.allVisible(By.id("nowy-profil")).isEmpty());
    }

    @When("I enter the invitation code {string}")
    public void enterCode(String code) {
        browser.type(By.id("kod"), code);
        browser.click(By.id("wejdz"));
    }

    @When("I create a profile {string}")
    public void createProfile(String nick) {
        browser.type(By.id("nick"), nick);
        browser.click(By.id("zaloz"));
    }

    @Then("I still see the invitation screen")
    public void invitationScreen() {
        assertEquals(1, browser.allVisible(By.id("wejscie")).size());
    }

    @Then("I still see the profile screen")
    public void profileScreen() {
        assertEquals(1, browser.allVisible(By.id("nowy-profil")).size());
    }

    @When("I publish the post {string}")
    public void publish(String text) {
        browser.type(By.id("tresc"), text);
        browser.click(By.cssSelector("#pisz button"));
    }

    @Then("the first post is {string} by {string}")
    public void firstPost(String text, String author) {
        browser.until("First post should be by " + author,
                () -> browser.text(By.cssSelector(FIRST_POST + ".kto b")).equals(author));
        assertTrue(browser.text(By.cssSelector(FIRST_POST)).contains(text));
    }

    @Then("the board has {int} posts")
    public void boardSize(int count) {
        assertEquals(count, browser.allVisible(POSTS).size());
    }

    @When("I press the sticker {string} under the first post")
    public void sticker(String sticker) {
        browser.click(By.cssSelector(FIRST_POST + "button[data-n='" + sticker + "']"));
    }

    @Then("only the sticker {string} is active under the first post")
    public void onlySticker(String sticker) {
        assertEquals(List.of(sticker), activeStickers());
    }

    @Then("no sticker is active under the first post")
    public void noSticker() {
        assertEquals(List.of(), activeStickers());
    }

    private List<String> activeStickers() {
        return browser.allVisible(By.cssSelector(FIRST_POST + "button[aria-pressed='true']")).stream()
                .map(e -> e.getAttribute("data-n")).toList();
    }

    @When("I open the tab {string}")
    public void tab(String tab) {
        browser.click(By.cssSelector("button[role='tab'][data-e='" + tab + "']"));
        WebElement screen = browser.visible(By.id("e-" + tab));
        assertTrue(screen.isDisplayed());
    }

    @When("I confirm the challenge {int} times")
    public void challenge(int times) {
        for (int i = 0; i < times; i++) {
            browser.click(By.id("zrobione"));
        }
    }

    @When("I save the profile note {string}")
    public void note(String text) {
        browser.type(By.id("o-mnie"), text);
        browser.click(By.id("zapisz-profil"));
    }
}
