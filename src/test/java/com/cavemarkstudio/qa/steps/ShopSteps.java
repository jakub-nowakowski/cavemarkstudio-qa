package com.cavemarkstudio.qa.steps;

import com.cavemarkstudio.qa.support.Browser;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ShopSteps {

    private static final String SHOP = "/sklep/pulsar/";
    private static final By CARDS = By.cssSelector("#siatka .prod");
    private static final By LINES = By.cssSelector(".poz");

    private final Browser browser;

    public ShopSteps(Browser browser) {
        this.browser = browser;
    }

    @When("I open the catalogue of {string}")
    public void openCatalogue(String series) {
        browser.open(SHOP + "produkty.html" + ("all".equals(series) ? "" : "?seria=" + series));
        browser.visible(CARDS);
    }

    @Then("the catalogue shows {int} products")
    public void catalogueSize(int count) {
        browser.until("Expected " + count + " products", () -> browser.allVisible(CARDS).size() == count);
        assertEquals("Produktów: " + count, browser.text(By.id("ile")));
    }

    @When("I filter by category {string}")
    public void filter(String category) {
        browser.click(By.cssSelector("button[data-kat='" + category + "']"));
    }

    @When("I sort by {string}")
    public void sort(String order) {
        new Select(browser.visible(By.id("sort"))).selectByVisibleText(order);
    }

    @Then("prices are sorted {string}")
    public void sorted(String direction) {
        List<BigDecimal> prices = browser.allVisible(By.cssSelector("#siatka .cena")).stream()
                .map(e -> amount(e.getText())).toList();
        Comparator<BigDecimal> order = Comparator.naturalOrder();
        assertTrue(prices.size() > 1);
        assertEquals(prices.stream().sorted("ascending".equals(direction) ? order : order.reversed()).toList(), prices);
    }

    private static BigDecimal amount(String text) {
        return new BigDecimal(Browser.clean(text).replaceAll("[^0-9,]", "").replace(',', '.'));
    }

    @Given("I open the product {string}")
    public void openProduct(String id) {
        browser.open(SHOP + "produkt.html?id=" + id);
    }

    @Then("the product price is {string}")
    public void productPrice(String price) {
        assertEquals(price, browser.text(By.id("cena")));
    }

    @When("I choose the size {string}")
    public void chooseSize(String size) {
        browser.click(By.xpath("//button[@data-w and normalize-space()='" + size + "']"));
    }

    @When("I increase the quantity {int} time(s)")
    public void increase(int times) {
        repeat(By.cssSelector("button[data-ile='1']"), times);
    }

    @When("I decrease the quantity {int} time(s)")
    public void decrease(int times) {
        repeat(By.cssSelector("button[data-ile='-1']"), times);
    }

    private void repeat(By button, int times) {
        for (int i = 0; i < times; i++) {
            browser.click(button);
        }
    }

    @Then("the product quantity is {int}")
    public void quantity(int expected) {
        // the counter shares its id with nothing else on the product page
        assertEquals(String.valueOf(expected), browser.text(By.cssSelector("output#ile")));
    }

    @When("I add the product to the cart")
    public void addToCart() {
        browser.click(By.id("do-koszyka"));
        browser.sees("Dodano:");
    }

    @When("I add {string} from the catalogue")
    public void addFromCatalogue(String id) {
        browser.click(By.cssSelector("#siatka button[data-dodaj='" + id + "']"));
    }

    @Given("the cart holds {string}")
    public void cartHolds(String id) {
        openProduct(id);
        addToCart();
        openCart();
    }

    @When("I open the cart")
    public void openCart() {
        browser.open(SHOP + "koszyk.html");
    }

    @Then("the cart has {int} item {string} in size {string}")
    public void cartItem(int count, String name, String size) {
        String line = browser.text(LINES);
        assertTrue(line.contains(name) && line.contains(size), line);
        assertEquals(String.valueOf(count), browser.text(By.cssSelector(".poz output")));
    }

    @Then("the cart has {int} line(s)")
    public void cartLines(int count) {
        browser.visible(LINES);
        assertEquals(count, browser.allVisible(LINES).size());
    }

    @Then("the cart total is {string}")
    public void cartTotal(String total) {
        assertTrue(browser.text(By.cssSelector(".suma-wiersz--razem")).endsWith(total));
    }

    @Then("the cart counter shows {int}")
    public void counter(int count) {
        browser.until("Cart counter should show " + count,
                () -> browser.text(By.id("licznik")).equals(String.valueOf(count)));
    }

    @When("I increase the first cart line")
    public void increaseLine() {
        browser.click(By.cssSelector("button[data-i='0'][data-zm='1']"));
    }

    @When("I remove the first cart line")
    public void removeLine() {
        browser.click(By.cssSelector("button[data-usun='0']"));
    }

    @When("I go to the order form")
    public void orderForm() {
        browser.clickText("Przejdź do zamówienia");
        browser.visible(By.id("formularz"));
    }

    @When("I choose the delivery {string}")
    public void delivery(String name) {
        browser.click(By.xpath("//label[contains(., '" + name + "')]/input[@name='dostawa']"));
    }

    @Then("the delivery cost is {string}")
    public void deliveryCost(String cost) {
        assertEquals(cost, browser.text(By.id("koszt-dostawy")));
    }

    @Then("the amount to pay is {string}")
    public void toPay(String amount) {
        assertEquals(amount, browser.text(By.id("do-zaplaty")));
    }

    @When("I fill in the order form with made-up data")
    public void fillIn() {
        browser.type(By.id("imie"), "Marek Przykładowy");
        browser.type(By.id("mail"), "marek@example.com");
        browser.type(By.id("ulica"), "Jaskiniowa 1");
        browser.type(By.id("kod"), "00-000");
        browser.type(By.id("miasto"), "Przykładowo");
        browser.click(By.id("zgoda"));
    }

    @When("I spoil the form: {}")
    public void spoil(String problem) {
        switch (problem) {
            case "name is empty" -> browser.type(By.id("imie"), "");
            case "name is only spaces" -> browser.type(By.id("imie"), "   ");
            case "e-mail is wrong" -> browser.type(By.id("mail"), "marek.example.com");
            case "postal code is wrong" -> browser.type(By.id("kod"), "00000");
            case "consent is missing" -> browser.click(By.id("zgoda"));
            default -> throw new IllegalArgumentException(problem);
        }
    }

    @When("I place the order")
    public void placeOrder() {
        browser.clickText("Zamawiam (na niby)");
    }
}
