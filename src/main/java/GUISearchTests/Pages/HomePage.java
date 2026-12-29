package GUISearchTests.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Allure;

import java.io.IOException;
import java.util.logging.Logger;

public class HomePage {
    private final WebDriver driver;
    Logger log = Logger.getLogger(HomePage.class.getName());
    ConfigManager configManager;
    Waits waits;

    private static final By searchBar = By.id("searchbox_input");
    private static final By userNameField = By.id("user-name");
    private static final By errorField = By.cssSelector("[data-test='error']");

   public HomePage(WebDriver driver) throws IOException {

       this.driver = driver;
       configManager = new ConfigManager();
       waits = new Waits(driver);
       log.info("Initialized HomePage");
       Allure.step("Initialized HomePage");

   }

    public ProductsPage enterCredentials(String username, String password)
    {
        waits.waitForElementToBeVisible(userNameField, 10);
         driver.findElement(userNameField).sendKeys(username, Keys.TAB, password, Keys.ENTER);
         log.info("Entered valid credentials and submitted the login form");
         Allure.step("Entered valid credentials and submitted the login form");
         return new ProductsPage(driver);
    }

   public HomePage openHomePage()
   {
       String url = configManager.getURL();
       driver.navigate().to(url);
       log.info("Opened the home page");
       Allure.step("Opened the home page");
       return this;
   }

   public String getErrorMessage()
   {

        waits.waitForElementToBeVisible(errorField, 10);
        String errorMessage = driver.findElement(errorField).getText();
        log.info("Retrieved the login error message");
        Allure.step("Retrieved the login error message: " + errorMessage);
        return errorMessage;
   }

    public HomePage enterInvalidCredentials(String username, String password)
    {
        waits.waitForElementToBeVisible(userNameField, 10);

        driver.findElement(userNameField).sendKeys(username, Keys.TAB, password, Keys.ENTER);
        log.info("Entered invalid credentials and submitted the login form");
        Allure.step("Entered invalid credentials and submitted the login form");
        return this;
    }


}
