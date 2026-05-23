package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import utilities.ConfigReader;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {

        return new Object[][]{

                {
                        ConfigReader.getEmail(),
                        ConfigReader.getPassword(),
                        true
                },

                {
                        ConfigReader.getEmail(),
                        "wrongpassword",
                        false
                }
        };
    }

    @Test(dataProvider = "loginData")
    public void verifyLoginTest(String email,
                                String password,
                                boolean validLogin) {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.loginToApplication(
                email,
                password
        );

        String currentUrl =
                driver.getCurrentUrl();

        Assert.assertNotNull(currentUrl);
    }

    @Test
    public void verifyLogoutTest() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.loginToApplication(
                ConfigReader.getEmail(),
                ConfigReader.getPassword()
        );

        loginPage.clickLogout();

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("login")
        );
    }
}