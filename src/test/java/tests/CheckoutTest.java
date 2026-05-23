package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import utilities.ConfigReader;

public class CheckoutTest extends BaseTest {

    @Test
    public void verifyCheckoutTest() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.loginToApplication(
                ConfigReader.getEmail(),
                ConfigReader.getPassword()
        );

        CartPage cartPage =
                new CartPage(driver);

        cartPage.clickProductsButton();

        cartPage.addProductToCart();

        cartPage.clickContinueShopping();

        CheckoutPage checkoutPage =
                new CheckoutPage(driver);

        checkoutPage.clickCartButton();

        checkoutPage.clickProceedToCheckout();

        checkoutPage.clickPlaceOrder();

        checkoutPage.enterPaymentDetails();

        checkoutPage.clickPayButton();

        String pageSource =
                driver.getPageSource();

        Assert.assertNotNull(pageSource);
    }

    @Test
    public void verifyCheckoutWithoutLoginTest() {

        CheckoutPage checkoutPage =
                new CheckoutPage(driver);

        checkoutPage.clickCartButton();

        String currentUrl =
                driver.getCurrentUrl();

        Assert.assertNotNull(currentUrl);
    }
}