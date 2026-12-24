package com.essence.steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.Locale;

public class BaseSteps {
    private final WebDriverLoggerSetUp webDriverLogger;

    public BaseSteps(WebDriverLoggerSetUp webDriverLogger) {
        this.webDriverLogger = webDriverLogger;
    }

    @Before
    public void openBrowser() {
        String browser = System.getProperty("browser", "chrome").trim().toLowerCase(Locale.ROOT);
        webDriverLogger.getLog().info("Running tests in {}", browser);

        WebDriver driver = switch (browser) {
            case "edge" -> new EdgeDriver();
            case "firefox" -> new FirefoxDriver();
            default -> {
                if (!browser.equals("chrome")) {
                    webDriverLogger.getLog().warn("Unknown browser '{}'; using chrome.", browser);
                }
                yield new ChromeDriver();
            }
        };
        webDriverLogger.setDriver(driver);
    }

    @After
    public void tearDown() {
        WebDriver driver = webDriverLogger.getDriver();
        try {
            driver.quit();
            webDriverLogger.getLog().info("Browser closed.");
        } catch (RuntimeException e) {
            webDriverLogger.getLog().warn("Browser cleanup failed.", e);
        }
    }
}
