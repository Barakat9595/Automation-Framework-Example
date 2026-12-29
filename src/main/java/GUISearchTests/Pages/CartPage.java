package GUISearchTests.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CartPage {

    private final WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    private static final By cartHeader = By.cssSelector("[data-test='title']");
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
        return this;
    }

    public double calculateTotalPrice()
    {
        double subtotal = 0;

        for (WebElement element : driver.findElements(
        pricesAtCheckout)) {
            subtotal += Double.parseDouble(element.getText().replace("$", ""));
        }
        return subtotal;
    }

    public double getTotalPrice()
    {
        String totalPriceText = driver.findElement(totalPrice).getText();
        String totalPriceValue = totalPriceText.split("\\$")[1];
        return Double.parseDouble(totalPriceValue);
    }

    public String getCartHeader()
    {
        return driver.findElement(cartHeader).getText();
    }

    public CartPage clickCheckout()
    {
        driver.findElement(checkoutButton).click();
        return this;
    }

    public CartPage clickContinue()
    {
        driver.findElement(continueButton).click();
        return this;
    }

    public CartPage clickFinish()
    {
        driver.findElement(finishBtn).click();
        return this;
    }

    public String getPageURL()
    {
        String URL = driver.getCurrentUrl();
        return URL;
    }

    public String getConfirmationHeader()
    {
        return driver.findElement(confirmationHeader).getText().toLowerCase();
    }




}

