package GUISearchTests.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import io.qameta.allure.Allure;

import java.util.logging.Logger;

public class CartPage {

    private final WebDriver driver;
    Logger log = Logger.getLogger(CartPage.class.getName());
    Waits waits;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.waits = new Waits(driver);
        log.info("Initialized CartPage");
        Allure.step("Initialized CartPage");
    }

    private static final By cartHeader = By.xpath("//span[text() = 'Your Cart']");
    private static final By cartItems = By.cssSelector("[data-test='cart-item']");
    private static final By checkoutButton = By.cssSelector("[data-test='checkout']");
    private static final By firstNameField = By.cssSelector("[data-test='firstName']");
    private static final By pricesAtCheckout = By.cssSelector("[data-test='inventory-item-price']");
    private static final By totalPrice = By.cssSelector("[data-test='subtotal-label']");
    private static final By finishBtn = By.cssSelector("[data-test='finish']");
    private static final By confirmationHeader = By.cssSelector("[data-test='complete-header']");
    private static final By continueButton = By.cssSelector("[data-test='continue']");

    public CartPage enterData()
    {
        driver.findElement(firstNameField).sendKeys("John", Keys.TAB, "Doe", Keys.TAB, "12345");
        log.info("Entered checkout customer data");
        Allure.step("Entered checkout customer data");
        return this;
    }

    public double calculateTotalPrice()
    {
        double subtotal = 0;

        for (WebElement element : driver.findElements(
        pricesAtCheckout)) {
            subtotal += Double.parseDouble(element.getText().replace("$", ""));
        }
        log.info("Calculated the cart item subtotal");
        Allure.step("Calculated the cart item subtotal: " + subtotal);
        return subtotal;
    }

    public double getTotalPrice()
    {
        String totalPriceText = driver.findElement(totalPrice).getText();
        String totalPriceValue = totalPriceText.split("\\$")[1];
        log.info("Retrieved the displayed checkout total price");
        Allure.step("Retrieved the displayed checkout total price: " + totalPriceValue);
        return Double.parseDouble(totalPriceValue);
    }

    public String getCartHeader()
    {
        waits.waitForElementToBeVisible(cartHeader, 10);
        String header = driver.findElement(cartHeader).getText();
        log.info("Retrieved the cart page header:" + header);
        Allure.step("Retrieved the cart page header: " + header);
        return header;
    }

    public CartPage clickCheckout()
    {
        driver.findElement(checkoutButton).click();
        log.info("Clicked the checkout button");
        Allure.step("Clicked the checkout button");
        return this;
    }

    public CartPage clickContinue()
    {
        driver.findElement(continueButton).click();
        log.info("Clicked the continue button");
        Allure.step("Clicked the continue button");
        return this;
    }

    public CartPage clickFinish()
    {
        driver.findElement(finishBtn).click();
        log.info("Clicked the finish button");
        Allure.step("Clicked the finish button");
        return this;
    }

    public String getPageURL()
    {
        String URL = driver.getCurrentUrl();
        log.info("Retrieved the current page URL");
        Allure.step("Retrieved the current page URL: " + URL);
        return URL;
    }

    public String getConfirmationHeader()
    {
        String confirmationHeaderText = driver.findElement(confirmationHeader).getText().toLowerCase();
        log.info("Retrieved the order confirmation header");
        Allure.step("Retrieved the order confirmation header: " + confirmationHeaderText);
        return confirmationHeaderText;
    }




}

