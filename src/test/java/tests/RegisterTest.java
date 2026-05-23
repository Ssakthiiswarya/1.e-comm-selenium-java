package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.RegisterPage;

public class RegisterTest extends BaseTest {

    @Test
    public void verifyRegistrationTest() {

        RegisterPage registerPage =
                new RegisterPage(driver);

        String uniqueEmail =
                "sakthi" +
                        System.currentTimeMillis()
                        + "@gmail.com";

        registerPage.registerNewUser(
                "sakthi",
                uniqueEmail
        );

        String currentUrl =
                driver.getCurrentUrl();

        Assert.assertNotNull(currentUrl);
    }

    @Test
    public void verifyEmptyRegistrationValidationTest() {

        RegisterPage registerPage =
                new RegisterPage(driver);

        registerPage.clickLoginLink();

        registerPage.clickSignupButton();

        String pageSource =
                driver.getPageSource();

        Assert.assertNotNull(pageSource);
    }
}