package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage extends BasePage {

    WebDriver driver;

    WebDriverWait wait;

    public CartPage(WebDriver driver) {

        super(driver);

        this.driver = driver;

        wait = new WebDriverWait(driver,
                Duration.ofSeconds(10));
    }

    By productsButton =
            By.xpath("//a[contains(text(),'Products')]");

    By addToCartButton =
            By.xpath("(//a[contains(text(),'Add to cart')])[1]");

    By continueShoppingButton =
            By.xpath("//button[contains(text(),'Continue Shopping')]");

    By cartButton =
            By.xpath("//a[contains(text(),'Cart')]");

    By removeButton =
            By.xpath("//a[@class='cart_quantity_delete']");

    By cartProduct =
            By.xpath("//td[@class='cart_description']/h4/a");

    public void clickProductsButton() {

        wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(productsButton)
        );

        driver.findElement(productsButton).click();
    }

    public void addProductToCart() {

        wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(addToCartButton)
        );

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].click();",
                driver.findElement(addToCartButton)
        );
    }

    public void clickContinueShopping() {

        wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(
                                continueShoppingButton
                        )
        );

        driver.findElement(
                continueShoppingButton
        ).click();
    }

    public void clickCartButton() {

        wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(cartButton)
        );

        driver.findElement(cartButton).click();
    }

    public void removeProduct() {

        wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(removeButton)
        );

        driver.findElement(removeButton).click();
    }

    public String getCartProductName() {

        wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(cartProduct)
        );

        return driver.findElement(cartProduct)
                .getText();
    }
}