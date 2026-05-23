package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {

    WebDriver driver;

    public CheckoutPage(WebDriver driver) {

        super(driver);

        this.driver = driver;
    }

    By cartButton =
            By.xpath("//a[contains(text(),'Cart')]");

    By proceedToCheckout =
            By.xpath("//a[contains(text(),'Proceed To Checkout')]");

    By placeOrderButton =
            By.xpath("//a[contains(text(),'Place Order')]");

    By nameOnCard =
            By.name("name_on_card");

    By cardNumber =
            By.name("card_number");

    By cvc =
            By.name("cvc");

    By expiryMonth =
            By.name("expiry_month");

    By expiryYear =
            By.name("expiry_year");

    By payButton =
            By.id("submit");

    public void clickCartButton() {

        driver.findElement(cartButton).click();
    }

    public void clickProceedToCheckout() {

        driver.findElement(proceedToCheckout).click();
    }

    public void clickPlaceOrder() {

        driver.findElement(placeOrderButton).click();
    }

    public void enterPaymentDetails() {

        driver.findElement(nameOnCard)
                .sendKeys("sakthi");

        driver.findElement(cardNumber)
                .sendKeys("123456789");

        driver.findElement(cvc)
                .sendKeys("123");

        driver.findElement(expiryMonth)
                .sendKeys("12");

        driver.findElement(expiryYear)
                .sendKeys("2030");
    }

    public void clickPayButton() {

        driver.findElement(payButton).click();
    }
}