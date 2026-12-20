package com.cavemarkstudio.qa.support;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;

/** Every browser scenario, passed or failed, ends with a screenshot in the report. */
public class Hooks {

    private final Browser browser;

    public Hooks(Browser browser) {
        this.browser = browser;
    }

    @After
    public void finish(Scenario scenario) {
        if (!browser.started()) {
            return;
        }
        try {
            scenario.attach(browser.driver().getScreenshotAs(OutputType.BYTES), "image/png", "Final screen");
        } finally {
            browser.release();
        }
    }

    @AfterAll
    public static void closeBrowsers() {
        Browser.quitAll();
    }
}
