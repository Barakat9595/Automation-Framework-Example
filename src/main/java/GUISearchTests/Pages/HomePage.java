package GUISearchTests.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

import java.io.IOException;

public class HomePage {
    private final WebDriver driver;
    ConfigManager configManager;
    Waits waits;

    private static final By searchBar = By.id("searchbox_input");
    private static final By userNameField = By.id("user-name");
    private static final By errorField = By.cssSelector("[data-test='error']");

   public HomePage(WebDriver driver) throws IOException {

       this.driver = driver;
       configManager = new ConfigManager();
       waits = new Waits(driver);

   }

    public ProductsPage enterCredentials(String username, String password)
    {
        waits.waitForElementToBeVisible(userNameField, 10);

         driver.findElement(userNameField).sendKeys(username, Keys.TAB, password, Keys.ENTER);
         return new ProductsPage(driver);
    }

   public HomePage openHomePage()
   {
       String url = configManager.getURL();
       driver.navigate().to(url);
       return this;
   }

   public String getErrorMessage()
   {

        waits.waitForElementToBeVisible(errorField, 10);
        return driver.findElement(errorField).getText();
   }

    public HomePage enterInvalidCredentials(String username, String password)
    {
        waits.waitForElementToBeVisible(userNameField, 10);

        driver.findElement(userNameField).sendKeys(username, Keys.TAB, password, Keys.ENTER);
        return this;
    }


}
