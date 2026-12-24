package com.essense.pages;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddToCartPage extends BasePage{

	public AddToCartPage(WebDriver driver, Logger log) {
		super(driver, log);
	}
	
	private final By cartPanel = By.cssSelector(".right-side-cart-area.cart-on");
	private final By checkoutButtonLinkLocator =
			By.cssSelector(".right-side-cart-area.cart-on a.essence-btn[href='checkout.html']");
	
	public boolean isDisplayed() {
		log.info("Checking if Add To Cart page is displayed");
		return waitForIsDisplayed(cartPanel);
	}

	public void clickCheckoutButton() {
		log.info("Clicking on Checkout Button");
		click(checkoutButtonLinkLocator);
	}
}
