package com.cavemarkstudio.qa.steps;

import com.cavemarkstudio.qa.support.Browser;

import io.cucumber.java.en.Then;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

/** Privacy and security checks: third-party requests, response headers, HTTPS. */
public class LegalSteps {

    private final Browser browser;

    public LegalSteps(Browser browser) {
        this.browser = browser;
    }

    @SuppressWarnings("unchecked")
    private List<String> hostsLoaded() throws InterruptedException {
        Thread.sleep(2000); // late scripts and fonts
        return (List<String>) browser.js(
                "return [...new Set(performance.getEntriesByType('resource').map(e => new URL(e.name).host))];");
    }

    @Then("the page loads nothing from {string}")
    public void loadsNothingFrom(String host) throws InterruptedException {
        List<String> hosts = hostsLoaded();
        assertFalse(hosts.contains(host), "The page asked " + host + " before any click. Hosts: " + hosts);
    }

    @Then("the page loads something from {string}")
    public void loadsSomethingFrom(String host) {
        browser.until("Nothing was loaded from " + host, () -> {
            try {
                return hostsLoaded().contains(host);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }
        });
    }

    /** Reads a header of the open page's address from inside the page (same origin, so every header is readable). */
    private String header(String name) {
        Object value = browser.driver().executeAsyncScript(
                "const done = arguments[arguments.length - 1];"
                        + "fetch(location.href, {cache: 'no-store'}).then(r => done(r.headers.get(arguments[0])), () => done(null));",
                name);
        return value == null ? null : value.toString();
    }

    @Then("the response has the header {string}")
    public void hasHeader(String name) {
        assumeTrue(Browser.BASE_URL.startsWith("https://"), "Headers come from the production server");
        assertNotNull(header(name), "Missing header " + name);
    }

    @Then("the response has the header {string} with {string}")
    public void hasHeaderWith(String name, String expected) {
        assumeTrue(Browser.BASE_URL.startsWith("https://"), "Headers come from the production server");
        String value = header(name);
        assertNotNull(value, "Missing header " + name);
        assertEquals(expected.toLowerCase(Locale.ROOT), value.toLowerCase(Locale.ROOT));
    }

    @Then("the plain HTTP address redirects to HTTPS")
    public void httpRedirects() throws Exception {
        assumeTrue(Browser.BASE_URL.startsWith("https://"), "Only the production server has HTTPS");
        String http = Browser.BASE_URL.replaceFirst("^https://", "http://") + "/";
        HttpClient client = HttpClient.newBuilder()
                .followRedirects(HttpClient.Redirect.NEVER)
                .connectTimeout(Duration.ofSeconds(15))
                .build();
        HttpResponse<Void> response = client.send(
                HttpRequest.newBuilder(URI.create(http)).method("HEAD", HttpRequest.BodyPublishers.noBody())
                        .header("User-Agent", "CaveMarkStudio-QA").build(),
                HttpResponse.BodyHandlers.discarding());
        assertEquals(301, response.statusCode(), "HTTP should answer with a permanent redirect");
        String location = response.headers().firstValue("location").orElse("");
        assertTrue(location.startsWith("https://"), "Redirect goes to " + location);
    }
}
