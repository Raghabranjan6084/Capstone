package stepdefs;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import utils.DriverFactory;
import pages.LoginPage;

public class CommonSteps {
    private final WebDriver driver = DriverFactory.getDriver();

    @Then("page URL should contain {string}")
    public void page_url_should_contain(String partial) {
        new LoginPage().waitFor(2);
        Assert.assertTrue(driver.getCurrentUrl().contains(partial),
                "Expected URL to contain: " + partial + " but was: " + driver.getCurrentUrl());
    }

    @Then("page title should be {string}")
    public void page_title_should_be(String title) {
        new LoginPage().waitFor(1);
        Assert.assertEquals(driver.getTitle(), title, "Page title mismatch");
    }

    @Then("element {string} should be visible")
    public void element_should_be_visible(String locator) {
        // Try by id first; if not found, try by className
        org.openqa.selenium.By by = By.id(locator);
        org.openqa.selenium.support.ui.WebDriverWait wait =
                new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(5));

        try {
            wait.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(by));
        } catch (Exception first) {
            // Fallback to className
            by = By.className(locator);
            wait.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(by));
        }

        Assert.assertTrue(driver.findElement(by).isDisplayed(),
                "Element not visible using id/className: '" + locator + "'");
    }


    @And("user presses browser back")
    public void user_presses_browser_back() {
        driver.navigate().back();
        new LoginPage().waitFor(2);
    }

    @Then("app logo text should be same across pages")
    public void app_logo_text_should_be_same_across_pages() {
        new LoginPage().waitFor(1);
        String first = driver.findElement(By.className("app_logo")).getText();
        driver.findElement(By.className("shopping_cart_link")).click();
        new LoginPage().waitFor(2);
        String second = driver.findElement(By.className("app_logo")).getText();
        Assert.assertEquals(first, second, "App logo text not consistent");
    }

    @Then("page title should be same across pages")
    public void page_title_should_be_same_across_pages() {
        String t1 = driver.getTitle();
        driver.findElement(By.className("shopping_cart_link")).click();
        new LoginPage().waitFor(1);
        String t2 = driver.getTitle();
        Assert.assertEquals(t1, t2, "Page title not consistent");

    }
}
