package GUITests.SearchTest;

import DataSources.DataProviders;
import org.testng.annotations.Test;

public class LoginScenarios extends SettingUpTests {


    @Test(dataProvider = "invalid-users", dataProviderClass = DataProviders.class)
    public void testLoginScenarios(String username, String password, String expectedErrorMessage) {
        String actualErrorMessage = homePage.openHomePage()
                .enterInvalidCredentials(username, password)
                .getErrorMessage();
        assert actualErrorMessage.equals(expectedErrorMessage) : "Expected error message: " + expectedErrorMessage + ", but got: " + actualErrorMessage;
    }
}
