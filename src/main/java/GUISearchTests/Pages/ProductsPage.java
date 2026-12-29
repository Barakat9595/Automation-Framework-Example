package GUISearchTests.Pages;

import io.qameta.allure.Allure;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
import java.util.logging.Logger;

public class ProductsPage {
    private final WebDriver driver;
    Waits waits;
    Logger log = Logger.getLogger(ProductsPage.class.getName());
    private static final By productPrice = By.cssSelector("[data-test='inventory-item-price']");
    private static final By addToCartButton = By.xpath("//button[text()='Add to cart']");
    private static final By pageHeader = By.cssSelector("[data-test='title']");
    private static final By cartIcon = By.cssSelector("[data-test='shopping-cart-link']");
    private static final By sortDropdown = By.cssSelector("[data-test='product-sort-container']");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        log.info("Initialized ProductsPage");
        Allure.step("Initialized ProductsPage");
        this.waits = new Waits(driver);
    }
    public ProductsPage addHighestTwoToCart() {
        Select sort = new Select(driver.findElement(sortDropdown));
        sort.selectByValue("hilo"); // price, high to low

        List<WebElement> buttons = driver.findElements(addToCartButton);
        buttons.get(0).click();
        buttons.get(1).click();

        log.info("Added the two highest-priced products to the cart");
        Allure.step("Added the two highest-priced products to the cart");
        return this;
    }

    public String getPageTitle()
    {
        waits.waitForElementToBeVisible(pageHeader, 10);
        String pageTitle = driver.findElement(pageHeader).getText();
        log.info("Retrieved the products page title");
        Allure.step("Retrieved the products page title: " + pageTitle);
        return pageTitle;
    }

    public CartPage goToCart() {
        driver.findElement(cartIcon).click();
        waits.waitForUrlToContain("cart.html", 10);
        log.info("Opened the shopping cart page");
        Allure.step("Opened the shopping cart page");
        return new CartPage(driver);
    }
}
