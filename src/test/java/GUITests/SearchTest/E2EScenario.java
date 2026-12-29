package GUITests.SearchTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class E2EScenario extends SettingUpTests {


    String cartExpectedHeader  = "Your Cart";
    String confirmationExpectedHeader = "thank you";
    String productsExpectedHeader = "Products";


    @Test
    public void testSearch(){
        String pageURL = configManager.getPageURL();
        String pageTitle = homePage.openHomePage().enterCredentials("standard_user", "secret_sauce").
                getPageTitle();
        Assert.assertEquals(pageTitle, productsExpectedHeader, "Page title does not match expected value.");
              String cartHeader = productsPage.addHighestTwoToCart()
                      .goToCart()
                      .getCartHeader();
        Assert.assertEquals(cartHeader, cartExpectedHeader, "Cart header does not match expected value.");

        double totalPrice = cartPage.clickCheckout()
                .enterData()
                .clickContinue()
                .calculateTotalPrice();

        double displayedTotalPrice = cartPage.getTotalPrice();
        Assert.assertEquals(totalPrice, displayedTotalPrice, "Total price does not match the sum of individual item prices.");
        String currentURL = cartPage.getPageURL();
        Assert.assertEquals(currentURL, pageURL, "Current URL does not match expected value.");

        String confirmationHeader = cartPage.clickFinish()
                .getConfirmationHeader();
        Assert.assertTrue(confirmationHeader.contains(confirmationExpectedHeader), "Confirmation header does not match expected value.");


    }


}
