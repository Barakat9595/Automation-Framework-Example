package GUISearchTests.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class ProductsPage {
    private final WebDriver driver;
    private static final By productPrice = By.cssSelector("[data-test='inventory-item-price']");
    private static final By addToCartButton = By.xpath("//button[text()='Add to cart']");
    private static final By pageHeader = By.cssSelector("[data-test='title']");
    private static final By cartIcon = By.cssSelector("[data-test='shopping-cart-link']");
    private static final By sortDropdown = By.cssSelector("[data-test='product-sort-container']");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    public ProductsPage addHighestTwoToCart() {
        Select sort = new Select(driver.findElement(sortDropdown));
        sort.selectByValue("hilo"); // price, high to low

        List<WebElement> buttons = driver.findElements(addToCartButton);
        buttons.get(0).click();
        buttons.get(1).click();


        return this;
    }

    public String getPageTitle()
    {
        String pageTitle = driver.findElement(pageHeader).getText();
        return pageTitle;
    }

    public CartPage goToCart() {
        driver.findElement(cartIcon).click();
        return new CartPage(driver);
    }
}
