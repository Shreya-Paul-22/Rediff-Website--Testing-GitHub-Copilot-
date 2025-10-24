package stepdefinitions;

import io.cucumber.java.en.*;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pageobjects.GainersPage;
import pageobjects.CreateAccountPage;
import pageobjects.BusinessPage;

public class RediffStepDefinitions {
    WebDriver driver;
    GainersPage gainersPage;
    CreateAccountPage createAccountPage;
    BusinessPage businessPage;

    @Before
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "C:/path/to/chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://money.rediff.com/");
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("I navigate to the Rediff Money homepage")
    public void iNavigateToTheRediffMoneyHomepage() {
        driver.get("https://money.rediff.com/");
        gainersPage = new GainersPage(driver);
    }

    @When("I click on Gainers")
    public void iClickOnGainers() {
        gainersPage.clickGainers();
    }

    @When("I select Daily and Group B")
    public void iSelectDailyAndGroupB() {
        gainersPage.selectDailyAndGroupB();
    }

    @Then("I validate the page URL contains gainers/groupb")
    public void iValidateThePageURLContainsGainersGroupB() {
        assert driver.getCurrentUrl().contains("gainers/groupb");
    }

    @Then("I display the total number of rows in the table")
    public void iDisplayTheTotalNumberOfRowsInTheTable() {
        System.out.println("Total rows: " + gainersPage.getTotalRows());
    }

    @Then("I display the details of row {int}")
    public void iDisplayTheDetailsOfRow(int rowNumber) {
        System.out.println("Row details: " + gainersPage.getRowDetails(rowNumber));
    }

    @Given("I navigate to the Rediff1 homepage")
    public void iNavigateToTheRediff1Homepage() {
        driver.get("https://www.rediff.com/");
        createAccountPage = new CreateAccountPage(driver);
    }

    @When("I click on the Create account link")
    public void iClickOnTheCreateAccountLink() {
        createAccountPage.clickCreateAccount();
    }

    @When("I click on the Business section")
    public void iClickOnTheBusinessSection() {
        businessPage = new BusinessPage(driver);
        businessPage.clickBusinessSection();
    }

    @When("I click on the first news link")
    public void iClickOnTheFirstNewsLink() {
        businessPage.clickFirstNewsLink();
    }
}