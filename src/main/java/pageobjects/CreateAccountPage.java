package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CreateAccountPage {
    WebDriver driver;

    public CreateAccountPage(WebDriver driver) {
        this.driver = driver;
    }

    By createAccountLink = By.linkText("Create account");

    public void clickCreateAccount() {
        driver.findElement(createAccountLink).click();
    }

    // Add methods for form filling and validation as needed
}