package GUISearchTests.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import io.qameta.allure.Allure;

import java.util.logging.Logger;

public class SearchResultsPage {
    private final WebDriver driver;
    Logger log = Logger.getLogger(SearchResultsPage.class.getName());
    private static final By fourthSearchResult = By.xpath("(//a[@data-testid='result-title-a'])[4]/span");
    Wait<WebDriver> wait;


    public SearchResultsPage(WebDriver driver)
    {
        this.driver = driver;
        log.info("Initialized SearchResultsPage");
        Allure.step("Initialized SearchResultsPage");
    }


    public void scrollToFourthResult()
    {
        wait = new FluentWait<>(driver)
                .withTimeout(java.time.Duration.ofSeconds(10))
                .pollingEvery(java.time.Duration.ofSeconds(1))
                .ignoring(ElementNotInteractableException.class)
                .ignoring(StaleElementReferenceException.class)
                .ignoring(NotFoundException.class)
                .ignoring(NoSuchElementException.class);

        wait.until(d -> {
            String script = "arguments[0].scrollIntoView();";
            ((JavascriptExecutor)driver).executeScript(script, d.findElement(fourthSearchResult));
            return true;
        });
        log.info("Scrolled to the fourth search result");
        Allure.step("Scrolled to the fourth search result");

    }

    public String getFourthSearchResultText()
    {
        String resultText = driver.findElement(fourthSearchResult).getText();
        log.info("Retrieved the fourth search result text");
        Allure.step("Retrieved the fourth search result text: " + resultText);
        return resultText;
    }

}
