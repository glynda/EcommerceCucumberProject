package com.essence.steps;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

public class WebDriverLoggerSetUp {
    private WebDriver driver;
    private final Logger log = LogManager.getLogger(WebDriverLoggerSetUp.class);

    public WebDriver getDriver() {
        if (driver == null) {
            throw new IllegalStateException("WebDriver is not initialized.");
        }
        return driver;
    }

    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }

    public Logger getLog() {
        return log;
    }
}
