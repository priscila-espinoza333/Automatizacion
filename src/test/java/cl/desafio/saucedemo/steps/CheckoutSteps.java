package cl.desafio.saucedemo.steps;

import cl.desafio.saucedemo.core.DriverFactory;
import cl.desafio.saucedemo.pages.*;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class CheckoutSteps {

    @And("I add {string} to the cart")
    public void iAddItemToCart(String productName) {
        InventoryPage inv = new InventoryPage(DriverFactory.getDriver());
        inv.isLoaded();
        inv.addToCartByName(productName);
    }

    @And("I open the cart")
    public void iOpenTheCart() {
        new InventoryPage(DriverFactory.getDriver()).openCart();
        new CartPage(DriverFactory.getDriver()).isLoaded();
    }

    @And("I proceed to checkout with first name {string}, last name {string}, postal code {string}")
    public void iProceedToCheckout(String first, String last, String zip) {
        CartPage cart = new CartPage(DriverFactory.getDriver());
        cart.clickCheckout();

        CheckoutInfoPage info = new CheckoutInfoPage(DriverFactory.getDriver());
        Assert.assertTrue(info.isLoaded(), "Checkout info not loaded");
        info.fillAndContinue(first, last, zip);
    }

    @Then("I should see the order overview")
    public void iShouldSeeOverview() {
        CheckoutOverviewPage ov = new CheckoutOverviewPage(DriverFactory.getDriver());
        Assert.assertTrue(ov.isLoaded(), "Overview not loaded");
    }

    @When("I finish the purchase")
    public void iFinishThePurchase() {
        new CheckoutOverviewPage(DriverFactory.getDriver()).finish();
    }

    @Then("I should see the success message {string}")
    public void iShouldSeeSuccessMessage(String expected) {
        String actual = new CheckoutCompletePage(DriverFactory.getDriver()).getSuccessMessage();
        Assert.assertEquals(actual, expected, "Success message mismatch");
    }
}
