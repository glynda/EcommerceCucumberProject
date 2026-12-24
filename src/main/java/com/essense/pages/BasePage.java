package com.essense.pages;


import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;


public class BasePage {
    protected WebDriver driver;
    protected Logger log;
    protected WebDriverWait wait;


    public BasePage(WebDriver driver, Logger log) {
        this.driver = driver;
        this.log = log;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }


    protected void openUrl(String url) {
        driver.get(url);
    }
    protected WebElement find(By locator) {
        return driver.findElement(locator);
    }
    protected List<WebElement> findAll(By locator) {
        return driver.findElements(locator);
    }


    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }
    protected void type(String text,By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).sendKeys(text);
    }

    protected void selectByVisibleText(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        JavascriptExecutor javascriptExecutor = (JavascriptExecutor) driver;
        javascriptExecutor.executeScript(
                "const select = arguments[0];"
                + "const text = arguments[1];"
                + "const option = Array.from(select.options).find(item => item.text.trim() === text);"
                + "if (!option) throw new Error('No select option found with text: ' + text);"
                + "select.value = option.value;"
                + "select.dispatchEvent(new Event('change', { bubbles: true }));"
                + "const niceSelect = select.nextElementSibling;"
                + "if (niceSelect && niceSelect.classList.contains('nice-select')) {"
                + "  const current = niceSelect.querySelector('.current');"
                + "  if (current) current.textContent = text;"
                + "  const options = niceSelect.querySelectorAll('.option');"
                + "  options.forEach(item => item.classList.remove('selected'));"
                + "  const selectedOption = Array.from(options).find(item => item.textContent.trim() === text);"
                + "  if (selectedOption) selectedOption.classList.add('selected');"
                + "}",
                element,
                text);
    }


    protected WebElement waitForElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }


    protected boolean waitForInvisibilityOfElement(By locator) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }
    protected boolean isDisplayed(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        }catch(NoSuchElementException e) {
            return false;
        }
    }
    protected boolean waitForIsDisplayed(By locator) {
        try {
            waitForElement(locator);
            return true;
        }catch(TimeoutException e) {
            return false;
        }
    }
    protected void waitForVisibilityOf(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }


    protected Alert waitForAlert() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.alertIsPresent());
        return driver.switchTo().alert();
    }


    public void acceptAlertIfPresent() {
        try {
            Alert alert = waitForAlert();
            log.info("Alert is present: " + alert.getText());
            alert.accept();
        } catch (TimeoutException e) {
            log.info("No alert is present.");
        }
    }


    public String getCurrentPageTitle() {
        return driver.getTitle();
    }


    protected void switchToNewWindowWithTitle(String expectedTitle) {
        // get the first window
        String firstWindow =  driver.getWindowHandle();
        // set all windows
        Set<String> allWindows=  driver.getWindowHandles();
        // iterate all windows
        Iterator<String> windowsIterator =  allWindows.iterator();
        while(windowsIterator.hasNext()) {
            String windowHandle =  windowsIterator.next().toString();
            // if window handle not equals first window, switch window
            if(!windowHandle.equals(firstWindow)) {
                driver.switchTo().window(windowHandle);
                getCurrentPageTitle().equals(expectedTitle);
                break;
            }
        }


    }


    public String getPageSource() {
        return driver.getPageSource();
    }


    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
    // switchto frame By iframe locator
    protected void switchToFrame(By frameLocator) {
        // using tagname to locate the iframe
        driver.switchTo().frame(find(frameLocator));


    }
    // press key by locator
    protected void pressKey(By locator, Keys key) {
        find(locator).sendKeys(key);
    }
    // pressing key anywhere in the page using Actions class, no need to find element locator
    public void pressKeyWithActions(Keys key) {
        log.info("Pressing " + key.name() + " using Actions class");
        Actions action = new Actions(driver);
        action.sendKeys(key).build().perform();
    }
    // using JavascriptExecutor to scroll to bottom of page
    public void scrollToBottom() {
        log.info("Scrolling to bottom");
        JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
        jsExecutor.executeScript("window.scrollTo(0,document.body.scrollHeight)");
    }
    // drag and drop
    protected void performDragAndDrop(By from, By to) {
        Actions action = new Actions(driver);
        action.dragAndDrop(find(from), find(to)).build().perform();
    }
    // hover over element
    protected void hoverOverElement(WebElement element) {
        Actions action = new Actions(driver);
        action.moveToElement(element).build().perform();
    }
    /** add Cookie */
    public void setCookie(Cookie ck) {
        log.info("Adding cookie "+ ck.getName());
        driver.manage().addCookie(ck);
        log.info("Cookie added");
    }
    /** Getting value of Cookie */
    public String getCookie(String name) {
        log.info("Getting value of Cookie");
        return driver.manage().getCookieNamed(name).getValue();
    }
    /** delete Cookie */
    public void deleteCookieIfPresent(String cookieName) {
        if (driver.manage().getCookieNamed(cookieName) == null) {
            log.info("Cookie " + cookieName + " is not present.");
            return;
        }
        log.info("Deleting cookie " + cookieName);
        driver.manage().deleteCookieNamed(cookieName);
        log.info("Cookie deleted");
    }


}

