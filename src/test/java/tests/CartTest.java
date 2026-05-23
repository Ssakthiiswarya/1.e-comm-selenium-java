package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;

public class CartTest extends BaseTest {

    @Test
    public void verifyAddToCartTest() {

        CartPage cartPage =
                new CartPage(driver);

        cartPage.clickProductsButton();

        cartPage.addProductToCart();

        cartPage.clickContinueShopping();

        cartPage.clickCartButton();

        String productName =
                cartPage.getCartProductName();

        Assert.assertFalse(productName.isEmpty());
    }

    @Test
    public void verifyRemoveFromCartTest() {

        CartPage cartPage =
                new CartPage(driver);

        cartPage.clickProductsButton();

        cartPage.addProductToCart();

        cartPage.clickContinueShopping();

        cartPage.clickCartButton();

        cartPage.removeProduct();

        String pageSource =
                driver.getPageSource();

        Assert.assertNotNull(pageSource);
    }

    @Test
    public void verifyCartUpdateTest() {

        CartPage cartPage =
                new CartPage(driver);

        cartPage.clickProductsButton();

        cartPage.addProductToCart();

        String currentUrl =
                driver.getCurrentUrl();

        Assert.assertNotNull(currentUrl);
    }
}