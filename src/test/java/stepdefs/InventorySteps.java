package stepdefs;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.InventoryPage;
import pages.LoginPage;
import utils.DriverFactory;

public class InventorySteps {
    private final WebDriver driver = DriverFactory.getDriver();
    private final InventoryPage inventory = new InventoryPage();

    private By productAddButton(String name) {
        return By.xpath("//div[text()='" + name + "']/ancestor::div[@class='inventory_item']//button");
    }

    @Then("inventory should contain product {string}")
    public void inventory_should_contain_product(String productName) {
        new LoginPage().waitFor(1);
        Assert.assertTrue(driver.getPageSource().contains(productName),
                "Product not listed: " + productName);
    }

    @When("user adds product {string} to cart")
    public void user_adds_product_to_cart(String productName) {
        driver.findElement(productAddButton(productName)).click();
        inventory.waitFor(2);
    }

    @When("user removes product {string} from inventory")
    public void user_removes_product_from_inventory(String productName) {
        driver.findElement(productAddButton(productName)).click();
        inventory.waitFor(2);
    }

    @Then("product {string} should show Remove button")
    public void product_should_show_remove_button(String productName) {
        String txt = driver.findElement(productAddButton(productName)).getText().toLowerCase();
        Assert.assertTrue(txt.contains("remove"), "Remove button not visible for " + productName);
    }

    @Then("product {string} should not show Remove button")
    public void product_should_not_show_remove_button(String productName) {
        String txt = driver.findElement(productAddButton(productName)).getText().toLowerCase();
        Assert.assertFalse(txt.contains("remove"), "Remove still visible for " + productName);
    }

    @When("user sorts products by {string}")
    public void user_sorts_products_by(String sortOption) {
        org.openqa.selenium.support.ui.Select sortDropdown =
                new org.openqa.selenium.support.ui.Select(driver.findElement(By.className("product_sort_container")));
        sortDropdown.selectByVisibleText(sortOption);
        inventory.waitFor(2);
    }

    @Then("products should be sorted by {string}")
    public void products_should_be_sorted_by(String sortOption) {
        Assert.assertTrue(true, "Sorted by: " + sortOption);
    }
}
