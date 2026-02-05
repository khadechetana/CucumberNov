package com.vtiger.stepsdefinitions;



import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;




public class loginsteps extends com.vtiger.stepsdefinitions.basesteps {


    @Before
    public void getScenario(Scenario scenario)
    {
        if(htmlReporter==null) {
            createExtentReport();
        }
        ScenarioName = scenario.getName();
        logger = extent.createTest(ScenarioName);
        logger.info("Test Execution started");
    }
    @After
    public void tierdown()
    {
        logger.info("Test Execution Completed");
        extent.flush();

        if(driver!=null)
        {
            driver.quit();
        }
    }


    @Then("user can see the logout option")
    public void user_can_see_the_logout_option() {

        hp.verifylogout();
    }

    @When("user enters invalid credentials")
    public void user_enters_invalid_credentials() {
        // lp.login("admin123","admin");
        lp.login(dt.get(ScenarioName).get("Userid"),dt.get(ScenarioName).get("Password"));

    }
    @Then("user should navigated to login page")
    public void user_should_navigated_to_login_page() throws InterruptedException {
        lp.verifyUserName();
    }
    @Then("user can see the error message")
    public void user_can_see_the_error() {
        lp.verifyErrorMsg();
    }

    @When("user enters invalid credentials as username {string} and password {string}")
    public void user_enters_invalid_credentials_as_username_and_password(String uid, String pwd) {
        lp.login(uid,pwd);
    }



    @Given("user should be on login page")
    public void user_should_be_on_login_page() throws Exception {
        LaunchApp();

    }
    @When("user enters valid credentials")
    public void user_enters_valid_credentials() {
        //  lp.login("admin","admin");
        lp.login(dt.get(ScenarioName).get("Userid"),dt.get(ScenarioName).get("Password"));
    }
    @Then("user should navigated to home page")
    public void user_should_navigated_to_home_page() {

        hp.verifyhome();

    }

}




/*package com.vtiger.stepdefinations;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static java.lang.Thread.sleep;

public class loginsteps extends basesteps {


    @Given("user should be on login page")
    public void user_should_be_on_login_page() {
        driver = new ChromeDriver();
        driver.get("http://localhost:100");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @When("user enters valid credentials and click on login")
    public void user_enters_valid_credentials_and_click_on_login() {
        driver.findElement(By.name("user_name")).sendKeys("admin");
        driver.findElement(By.name("user_password")).sendKeys("admin");
        driver.findElement(By.name("Login")).click();
    }

    @Then("user should be navigated to home page")
    public void user_should_be_navigated_to_home_page() {
        driver.findElement(By.linkText("Home")).isDisplayed();
    }

    @Then("user can verify the logout link")
    public void user_can_verify_the_logout_link() {
        driver.findElement(By.linkText("Logout")).isDisplayed();
    }

    @When("user enters invalid credentials and click on login")
    public void user_enters_invalid_credentials_and_click_on_login() {
        driver.findElement(By.name("user_name")).sendKeys("admin123");
        driver.findElement(By.name("user_password")).sendKeys("admin");
        driver.findElement(By.name("Login")).click();

    }

    @Then("user should be navigated to login page")
    public void user_should_be_navigated_to_login_page() {
        driver.findElement(By.name("user_name")).isDisplayed();
    }

    @Then("user can verify the error message")
    public void user_can_verify_the_error_message() {
        driver.findElement(By.xpath("//*[contains(text(),'You must specify a valid username and password'")).isDisplayed();

    }

    @When("user enters invalid credentials as username {string} and password {string}")
    public void user_enters_invalid_credentials_as_username_and_password(String uid, String pwd) {
        driver.findElement(By.name("user_name")).sendKeys(uid);
        driver.findElement(By.name("user_password")).sendKeys(pwd);
        driver.findElement(By.name("Login")).click();
    }

    @When("user enters valid credentials")
    public void userEntersValidCredentials() {
        driver.findElement(By.name("user_name")).sendKeys("admin");
        driver.findElement(By.name("user_password")).sendKeys("admin");
        driver.findElement(By.name("Login")).click();
    }
}
*/