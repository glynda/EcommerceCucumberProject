package com.essence.steps;

import com.essense.pages.AddToCartPage;
import com.essense.pages.EssenseHomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

public class AddToCartSteps {
    private final EssenseHomePage essenseHomePage;
    private AddToCartPage addToCartPage;
    private final WebDriver driver;

    public AddToCartSteps(WebDriverLoggerSetUp context) {
        driver = context.getDriver();
        essenseHomePage = new EssenseHomePage(context.getDriver(), context.getLog());
    }

    @Given("user is on the Essense Add To Cart Page")
    public void user_is_on_the_essense_add_to_cart_page() {
        essenseHomePage.openPage();
        addToCartPage = essenseHomePage.clickAddToCartButton();
        assertTrue(addToCartPage.isDisplayed());

    }

    @When("user clicks the Checkout button")
    public void user_clicks_the_checkout_button() {
        addToCartPage.clickCheckoutButton();
    }

    @Then("user should be navigated to Checkout page")
    public void user_should_be_navigated_to_checkout_page() {
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(webDriver -> webDriver.getCurrentUrl().endsWith("checkout.html"));
        assertTrue(driver.getCurrentUrl().endsWith("checkout.html"));
    }
}
