package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class GainersPage {
    WebDriver driver;

    public GainersPage(WebDriver driver) {
        this.driver = driver;
    }

    By gainersLink = By.linkText("Gainers");
    By dailyDropdown = By.id("daily");
    By groupBDropdown = By.id("groupB");
    By tableRows = By.xpath("//table[@id='gainersTable']/tbody/tr");

    public void clickGainers() {
        driver.findElement(gainersLink).click();
    }

    public void selectDailyAndGroupB() {
        driver.findElement(dailyDropdown).click();
        driver.findElement(groupBDropdown).click();
    }

    public int getTotalRows() {
        return driver.findElements(tableRows).size();
    }

    public String getRowDetails(int rowNumber) {
        List<WebElement> rows = driver.findElements(tableRows);
        if (rowNumber > 0 && rowNumber <= rows.size()) {
            return rows.get(rowNumber - 1).getText();
        } else {
            return "Invalid row number";
        }
    }
}