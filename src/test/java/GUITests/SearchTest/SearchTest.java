package GUITests.SearchTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTest extends SettingUpTests {

    String searchData  = "TestNG";
    String expectedResult = "TestNG Tutorial";

    @Test
    public void testSearch(){
        homePage.openHomePage().enterCredentials("standard_user", "secret_sauce")
                .addHighestTwoToCart()
                .goToCart();


    }


}
