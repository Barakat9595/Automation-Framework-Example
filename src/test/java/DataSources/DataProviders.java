package DataSources;

import org.testng.annotations.DataProvider;

public class DataProviders {


    @DataProvider(name = "invalid-users")
    Object [][] testCredentials()
    {
        return new Object[][]
                {
                        {"locked_out_user","secret_sauce","Epic sadface: Sorry, this user has been locked out."},
                        {"","secret_sauce","Epic sadface: Username is required"},
                        {"standard_user","not_secret_sauce","Epic sadface: Username and password do not match any user in this service"},
                        {"aaaaaaa","secret_sauce","Epic sadface: Username and password do not match any user in this service"}
                };
    }
}
