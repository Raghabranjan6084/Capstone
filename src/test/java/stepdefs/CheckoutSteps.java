package stepdefs;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.CheckoutPage;
import utils.DriverFactory;

public class CheckoutSteps {
    private final WebDriver driver = DriverFactory.getDriver();
    private final CheckoutPage checkout = new CheckoutPage();

    @When("user enters checkout details first name {string} last name {string} postal code {string}")
    public void user_enters_checkout_details(String first, String last, String zip) {
        checkout.enterDetails(first, last, zip);
        checkout.waitFor(2);
    }

    @Then("checkout error should contain {string}")
    public void checkout_error_should_contain(String expected) {
        String error = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
        Assert.assertTrue(error.contains(expected), "Checkout error not matching. Got: " + error);
    }

    @When("user clicks Cancel on checkout")
    public void user_clicks_cancel_on_checkout() {
        driver.findElement(By.id("cancel")).click();
        checkout.waitFor(2);
    }

    // ✅ New unique step: checks the on-page HEADER (not browser title)
    @Then("page header should be {string}")
    public void page_header_should_be(String expected) {
        String pageTitle = driver.findElement(By.className("title")).getText();
        Assert.assertEquals(pageTitle, expected, "Header text mismatch");
    }

    @When("user clicks Finish")
    public void user_clicks_finish() {
        checkout.finishOrder();
        checkout.waitFor(2);
    }

    @Then("success banner text should be {string}")
    public void success_banner_text_should_be(String expected) {
        Assert.assertEquals(checkout.getSuccessMessage(), expected);
    }

    @When("user clicks Back Home")
    public void user_clicks_back_home() {
        driver.findElement(By.id("back-to-products")).click();
        checkout.waitFor(2);
    }
}
