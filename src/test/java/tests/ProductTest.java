package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductPage;

public class ProductTest extends BaseTest {

    @Test
    public void verifyProductSearchTest() {

        ProductPage productPage =
                new ProductPage(driver);

        productPage.clickProductsButton();

        productPage.searchProduct("Tshirt");

        String pageSource =
                driver.getPageSource();

        Assert.assertNotNull(pageSource);
    }

    @Test
    public void verifyCategoryNavigationTest() {

        ProductPage productPage =
                new ProductPage(driver);

        productPage.clickProductsButton();

        productPage.clickCategory();

        String currentUrl =
                driver.getCurrentUrl();

        Assert.assertNotNull(currentUrl);
    }

    @Test
    public void verifyProductDetailsTest() {

        ProductPage productPage =
                new ProductPage(driver);

        productPage.clickProductsButton();

        productPage.openFirstProduct();

        String name =
                productPage.getProductName();

        String price =
                productPage.getProductPrice();

        Assert.assertFalse(name.isEmpty());

        Assert.assertFalse(price.isEmpty());
    }
}