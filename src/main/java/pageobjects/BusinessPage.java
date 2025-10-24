package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BusinessPage {
    WebDriver driver;

    public BusinessPage(WebDriver driver) {
        this.driver = driver;
    }

    By businessSection = By.linkText("Business");
    By firstNewsLink = By.xpath("(//div[@class='news']//a)[1]");

    public void clickBusinessSection() {
        driver.findElement(businessSection).click();
    }

    public void clickFirstNewsLink() {
        driver.findElement(firstNewsLink).click();
    }
}