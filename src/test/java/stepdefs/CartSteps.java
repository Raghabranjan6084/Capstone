package stepdefs;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.CartPage;
import pages.InventoryPage;
import utils.DriverFactory;

public class CartSteps {
    private final WebDriver driver = DriverFactory.getDriver();
    private final InventoryPage inventory = new InventoryPage();
    private final CartPage cart = new CartPage();

    @When("user opens cart")
    public void user_opens_cart() {
        inventory.goToCart();
        inventory.waitFor(2);
    }

    @Then("cart badge should show {string}")
    public void cart_badge_should_show(String count) {
        String badge = driver.findElement(By.className("shopping_cart_badge")).getText();
        Assert.assertEquals(badge, count, "Cart badge mismatch");
    }

    @Then("cart badge should not be visible")
    public void cart_badge_should_not_be_visible() {
        boolean present = driver.findElements(By.className("shopping_cart_badge")).size() > 0;
        Assert.assertFalse(present, "Cart badge still visible");
    }

    @Then("cart should contain product {string}")
    public void cart_should_contain_product(String product) {
        String name = driver.findElement(By.className("inventory_item_name")).getText();
        Assert.assertEquals(name, product, "Cart product mismatch");
    }

    @When("user clicks Continue Shopping")
    public void user_clicks_continue_shopping() {
        driver.findElement(By.id("continue-shopping")).click();
        cart.waitFor(2);
    }

    @When("user clicks Checkout")
    public void user_clicks_checkout() {
        cart.clickCheckout();
        cart.waitFor(2);
    }
}
