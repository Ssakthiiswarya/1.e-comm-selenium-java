package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage extends BasePage {

    WebDriver driver;

    public ProductPage(WebDriver driver) {

        super(driver);

        this.driver = driver;
    }

    By productsButton =
            By.xpath("//a[contains(text(),'Products')]");

    By searchBox =
            By.id("search_product");

    By searchButton =
            By.id("submit_search");

    By firstProduct =
            By.xpath("(//a[contains(text(),'View Product')])[1]");

    By category =
            By.xpath("(//a[contains(text(),'Women')])[1]");

    By productName =
            By.xpath("//div[@class='product-information']/h2");

    By productPrice =
            By.xpath("//div[@class='product-information']/span/span");

    public void clickProductsButton() {

        driver.findElement(productsButton).click();
    }

    public void searchProduct(String product) {

        WebDriverWait wait =
                new WebDriverWait(driver,
                        Duration.ofSeconds(10));

        wait.until(ExpectedConditions
                .visibilityOfElementLocated(searchBox));

        driver.findElement(searchBox)
                .sendKeys(product);

        driver.findElement(searchButton).click();
    }

    public void clickCategory() {

        driver.findElement(category).click();
    }

    public void openFirstProduct() {

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].click();",
                driver.findElement(firstProduct)
        );
    }

    public String getProductName() {

        return driver.findElement(productName).getText();
    }

    public String getProductPrice() {

        return driver.findElement(productPrice).getText();
    }
}