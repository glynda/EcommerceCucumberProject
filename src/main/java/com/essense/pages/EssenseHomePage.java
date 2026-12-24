package com.essense.pages;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EssenseHomePage extends BasePage {
    private final String pageUrl = "http://localhost:5500/ATE_PEP2_Testing_Using_TestNG/index.html";
    private final By addToCartButton = By.id("essenceCartBtn");

    public EssenseHomePage(WebDriver driver, Logger log) {
        super(driver, log);
    }

    public void openPage() {
        log.info("Opening Essence home page");
        openUrl(pageUrl);
    }

    public AddToCartPage clickAddToCartButton() {
        log.info("Opening the Add to Cart page");
        click(addToCartButton);
        return new AddToCartPage(driver, log);
    }
}
