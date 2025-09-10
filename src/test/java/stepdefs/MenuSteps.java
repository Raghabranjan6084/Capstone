package stepdefs;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.LoginPage;
import utils.DriverFactory;

public class MenuSteps {
    private final WebDriver driver = DriverFactory.getDriver();

    @When("user opens side menu")
    public void user_opens_side_menu() {
        driver.findElement(By.id("react-burger-menu-btn")).click();
        new LoginPage().waitFor(1);
    }

    @When("user clicks Logout")
    public void user_clicks_logout() {
        driver.findElement(By.id("logout_sidebar_link")).click();
        new LoginPage().waitFor(2);
    }

    @When("user clicks About")
    public void user_clicks_about() {
        driver.findElement(By.id("about_sidebar_link")).click();
        new LoginPage().waitFor(3);
    }

    @When("user clicks Reset App State")
    public void user_clicks_reset_app_state() {
        driver.findElement(By.id("reset_sidebar_link")).click();
        new LoginPage().waitFor(1);
    }

    @Then("user should be on login page")
    public void user_should_be_on_login_page() {
        Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo.com"),
                "Not on login page after logout");
    }

    @Then("menu should show options {string}")
    public void menu_should_show_options(String csv) {
        boolean about = driver.findElement(By.id("about_sidebar_link")).isDisplayed();
        boolean logout = driver.findElement(By.id("logout_sidebar_link")).isDisplayed();
        boolean reset  = driver.findElement(By.id("reset_sidebar_link")).isDisplayed();
        Assert.assertTrue(about && logout && reset, "Not all menu options visible");
    }
}
