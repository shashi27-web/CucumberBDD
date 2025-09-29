package stepDefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;
import java.util.Map;

public class LoginSteps {
    WebDriver driver;

    @Given("Open browser")
    public void open_browser() {
        System.setProperty("webdriver.Chrome.driver", "C://Drivers//chromedriver//chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @And("Enter the URL \"([^\"]*)\"$")
    public void enter_the_URL(String url) {
        driver.get(url);
    }

    @And("Click on my Account Menu")
    public void click_on_my_account_menu() {
        driver.findElement(By.linkText("My Account")).click();
    }

    //Login with parameters
//    @And("Enter registered username and password")
//    public void enter_registered_username_and_password() {
//        driver.findElement(By.id("username")).sendKeys("pavanoltraining");
//        driver.findElement(By.id("password")).sendKeys("Test@selenium123");
//    }

    //Login with Examples keyboard
//    @When("Enter registered username= {string} and password= {string}")
//    public void enter_registered_username_and_password(String user, String pwd) {
//        driver.findElement(By.id("username")).sendKeys(user);
//        driver.findElement(By.id("password")).sendKeys(pwd);
//    }

       //Login with data table method
//    @When("Enter registered username and password")
//    public void enter_registered_username_and_password(DataTable credentials) {
//        List<List<String>> data = credentials.asLists(String.class);
//        driver.findElement(By.id("username")).sendKeys(data.get(0).get(0));
//        driver.findElement(By.id("password")).sendKeys(data.get(0).get(1));
//    }

    //Login with data table method using header
    @When("Enter registered username and password")
    public void enter_registered_username_and_password(DataTable credentials) {
        List<Map<String,String>> data = credentials.asMaps(String.class,String.class);
        driver.findElement(By.id("username")).sendKeys(data.getFirst().get("user"));
        driver.findElement(By.id("password")).sendKeys(data.getFirst().get("pwd"));
    }


    @And("Click on login button")
    public void click_on_login_button() {
        driver.findElement(By.name("login")).click();
    }

    @Then("User must successfully login to the web page")
    public void user_must_successfully_login_to_the_web_page() {
        String Text =driver.findElement(By.xpath("//*[@id='page-36']/div/div[1]/div/p[1]/strong")).getText();
        Assert.assertTrue(Text.contains("pavanoltraining"));
    }

    @Then("Verify login")
    public void verify_login_error_message() {
        String errormsg = driver.findElement(By.xpath("//*[@id='page-36']/div/div[1]/ul/li/strong")).getText();
        if (errormsg.toUpperCase().contains("ERROR")) {
            Assert.assertTrue(true);
        } else {
            Assert.fail("Expected error message not displayed. Found: " + errormsg);
        }
        driver.quit();
    }


}
