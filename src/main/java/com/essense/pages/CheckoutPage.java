package com.essense.pages;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {
    public CheckoutPage(WebDriver driver, Logger log) {
        super(driver, log);
    }

    private final String pageUrl = "http://localhost:5500/ATE_PEP2_Testing_Using_TestNG/checkout.html";
    private final By firstNameLocator = By.id("first_name");
    private final By lastNameLocator = By.id("last_name");
    private final By countryLocator = By.id("country");
    private final By streetAddressLocator = By.id("street_address");
    private final By postcodeLocator = By.id("postcode");
    private final By cityLocator = By.id("city");
    private final By stateLocator = By.id("state");
    private final By phoneNumberLocator = By.id("phone_number");
    private final By emailAddressLocator = By.id("email_address");
    private final By placeOrderLinkLocator =
            By.cssSelector(".order-details-confirmation a.essence-btn");
    
    public void openPage() {
        log.info("Opening Checkout page");
        openUrl(pageUrl);
        log.info("Checkout page opened successfully");
    }
    public void enterBillingAddressDetails() {
        log.info("Entering billing address details");
        type("Glynda", firstNameLocator);
        type("Surot", lastNameLocator);
        selectByVisibleText(countryLocator, "Canada");
        type("123 Main St", streetAddressLocator);
        type("M5V 2T6", postcodeLocator);
        type("Toronto", cityLocator);
        type("Ontario", stateLocator);
        type("1234567890", phoneNumberLocator);
        type("glynda.surot@test.com", emailAddressLocator);
    }

    public void clickPlaceOrderButton() {
        click(placeOrderLinkLocator);
    }
}
