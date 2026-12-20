package com.cavemarkstudio.qa.steps;

import com.cavemarkstudio.qa.support.Browser;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BlogSteps {

    private static final By POSTS = By.cssSelector("#lista-wpisow a");
    private static final By NEXT = By.xpath("//div[@class='wpis__nawigacja']/a[contains(., '→')]");

    private final Browser browser;

    public BlogSteps(Browser browser) {
        this.browser = browser;
    }

    @Then("the list has {int} posts")
    public void listSize(int count) {
        browser.visible(POSTS);
        assertEquals(count, browser.allVisible(POSTS).size());
    }

    @When("I open post number {int} from the list")
    public void openPost(int number) {
        browser.click(By.cssSelector("#lista-wpisow a:nth-child(" + number + ")"));
    }

    @When("I go to the next post {int} times")
    public void next(int times) {
        for (int i = 0; i < times; i++) {
            String before = browser.driver().getCurrentUrl();
            browser.click(NEXT);
            browser.until("Next post did not open", () -> !browser.driver().getCurrentUrl().equals(before));
        }
    }

    @Then("there is no link to a next post")
    public void noNext() {
        assertEquals(0, browser.allVisible(NEXT).size());
    }
}
