package GUITests.SearchTest;

import GUISearchTests.Pages.ConfigManager;
import GUISearchTests.Pages.HomePage;
import GUISearchTests.Pages.SearchResultsPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.IOException;
import java.util.logging.Logger;

public abstract class SettingUpTests {
    WebDriver driver;
    HomePage homePage;
    SearchResultsPage searchResultsPage;
    ConfigManager configManager;
    Logger log = Logger.getLogger(SettingUpTests.class.getName());
    @BeforeMethod
    public void setUp() throws IOException {
        configManager = new ConfigManager();
        String browser = configManager.getBrowser();
        if (browser.equalsIgnoreCase("chrome"))
        {
            log.info("Launching Chrome browser");
            driver = new ChromeDriver();


        }
        else if (browser.equalsIgnoreCase("firefox"))
        {
            log.info("Launching Firefox browser");
            driver = new FirefoxDriver();
        }
        else if (browser.equalsIgnoreCase("edge"))
        {
            log.info("Launching Edge browser");
            driver = new EdgeDriver();
        }
        else
        {
            throw new IllegalArgumentException("Invalid browser specified in config.properties: " + browser);
        }
        driver.manage().window().maximize();
        homePage = new HomePage(driver);
        searchResultsPage = new SearchResultsPage(driver);

    }

    @AfterMethod
    public void endSession(){
        driver.quit();
    }
}
