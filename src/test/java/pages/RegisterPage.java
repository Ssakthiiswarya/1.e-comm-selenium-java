package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {

    WebDriver driver;

    public RegisterPage(WebDriver driver) {

        super(driver);

        this.driver = driver;
    }

    By loginLink =
            By.xpath("//a[contains(text(),'Signup / Login')]");

    By name =
            By.xpath("//input[@data-qa='signup-name']");

    By email =
            By.xpath("//input[@data-qa='signup-email']");

    By signupButton =
            By.xpath("//button[@data-qa='signup-button']");

    public void clickLoginLink() {

        driver.findElement(loginLink).click();
    }

    public void enterName(String userName) {

        driver.findElement(name).sendKeys(userName);
    }

    public void enterEmail(String userEmail) {

        driver.findElement(email).sendKeys(userEmail);
    }

    public void clickSignupButton() {

        driver.findElement(signupButton).click();
    }

    public void registerNewUser(String userName,
                                String userEmail) {

        clickLoginLink();

        enterName(userName);

        enterEmail(userEmail);

        clickSignupButton();
    }
}