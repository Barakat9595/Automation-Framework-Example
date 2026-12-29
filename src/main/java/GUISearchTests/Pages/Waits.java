package GUISearchTests.Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.logging.Logger;

public class Waits {

    WebDriver driver;
    Logger log = Logger.getLogger(Waits.class.getName());
    FluentWait<WebDriver> wait;

    public Waits(WebDriver driver) {
        this.driver = driver;
    }

    public void waitForElementToBeVisible(By element, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
            wait.until(ExpectedConditions.visibilityOfElementLocated(element));
        }catch (NoSuchElementException | TimeoutException e)
        {
            log.warning("waited for element to be visible but it was not found: " + element.toString());
        }
    }

    public void waitForElementToBeClickable(By element, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
            wait.until(ExpectedConditions.elementToBeClickable(element));
        }catch (NoSuchElementException | TimeoutException e)
        {
            log.warning("waited for element to be clickable but it was not found: " + element.toString());
        }
    }

    public void waitForElementToBePresent(By element, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
            wait.until(ExpectedConditions.presenceOfElementLocated(element));
        }catch (NoSuchElementException | TimeoutException e)
        {
            log.warning("waited for element to be present but it was not found: " + element.toString());
        }
    }

    public void waitForUrlToContain(String text, int timeoutInSeconds) {
        new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds))
                .until(ExpectedConditions.urlContains(text));
    }



}
