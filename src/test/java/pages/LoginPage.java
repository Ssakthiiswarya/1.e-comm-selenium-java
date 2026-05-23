package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {

        super(driver);

        this.driver = driver;
    }

    By loginLink =
            By.xpath("//a[contains(text(),'Signup / Login')]");

    By email =
            By.xpath("//input[@data-qa='login-email']");

    By password =
            By.xpath("//input[@data-qa='login-password']");

    By loginButton =
            By.xpath("//button[@data-qa='login-button']");

    By logoutButton =
            By.xpath("//a[@href='/logout']");

    public void clickLoginLink() {

        driver.findElement(loginLink).click();
    }

    public void enterEmail(String userEmail) {

        driver.findElement(email).sendKeys(userEmail);
    }

    public void enterPassword(String userPassword) {

        driver.findElement(password).sendKeys(userPassword);
    }

    public void clickLoginButton() {

        driver.findElement(loginButton).click();
    }

    public void clickLogout() {

        driver.findElement(logoutButton).click();
    }

    public void loginToApplication(String userEmail,
                                   String userPassword) {

        clickLoginLink();

        enterEmail(userEmail);

        enterPassword(userPassword);

        clickLoginButton();
    }
}