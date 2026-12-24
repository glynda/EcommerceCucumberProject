package com.essence.steps;

import com.essense.pages.AddToCartPage;
import com.essense.pages.EssenseHomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.Assert.assertTrue;

public class EssenseHomeSteps {
    private final EssenseHomePage essenseHomePage;
    private AddToCartPage addToCartPage;

    public EssenseHomeSteps(WebDriverLoggerSetUp context) {
        essenseHomePage = new EssenseHomePage(context.getDriver(), context.getLog());
    }

    @Given("the user is on the Essence home page")
    public void user_is_on_the_essense_home_page() {
        essenseHomePage.openPage();
    }

    @When("the user opens the add-to-cart page")
    public void user_clicks_the_add_to_cart_button() {
        addToCartPage = essenseHomePage.clickAddToCartButton();
    }

    @Then("the Add To Cart page should be displayed")
    public void the_add_to_cart_page_should_be_displayed() {
        assertTrue(addToCartPage.isDisplayed());
    }
}
