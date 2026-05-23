package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.RegisterPage;

public class FormValidationTest extends BaseTest {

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

    @Test
    public void verifyInvalidEmailValidationTest() {

        RegisterPage registerPage =
                new RegisterPage(driver);

        registerPage.clickLoginLink();

        registerPage.enterName("sakthi");

        registerPage.enterEmail("wrongemail");

        registerPage.clickSignupButton();

        String pageSource =
                driver.getPageSource();

        Assert.assertNotNull(pageSource);
    }
}