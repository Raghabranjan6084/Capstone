package stepdefs;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.LoginPage;
import utils.DriverFactory;

public class LoginSteps {
    private final WebDriver driver = DriverFactory.getDriver();
    private final LoginPage login = new LoginPage();

    @Given("user is on login page")
    public void user_is_on_login_page() {
        login.open();
        login.waitFor(1);
    }

    @When("user logs in with username {string} and password {string}")
    public void user_logs_in_with_username_and_password(String username, String password) {
        login.login(username, password);
        login.waitFor(2);
    }

    @Then("user should be on inventory page")
    public void user_should_be_on_inventory_page() {
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"),
                "Not landed on inventory page");
    }

    @Then("login error message should contain {string}")
    public void login_error_message_should_contain(String expected) {
        String msg = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
        Assert.assertTrue(msg.contains(expected), "Error not containing expected text. Got: " + msg);
    }
}
