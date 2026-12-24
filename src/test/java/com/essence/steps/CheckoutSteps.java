package com.essence.steps;

import com.essense.pages.CheckoutPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class CheckoutSteps {
    private final CheckoutPage checkoutPage;

    public CheckoutSteps(WebDriverLoggerSetUp context) {
        checkoutPage = new CheckoutPage(context.getDriver(), context.getLog());
    }

    @Given("user is on Essence Checkout page")
    public void user_is_on_essence_checkout_page() {
        checkoutPage.openPage();
    }

    @When("user enters all required details in the Billing Address")
    public void user_enters_all_required_details_in_the_billing_address() {
        checkoutPage.enterBillingAddressDetails();

    }

    @Then("user is able to click on the Place Order button")
    public void user_is_able_to_click_on_the_place_order_button() {
        checkoutPage.clickPlaceOrderButton();
    }
}
