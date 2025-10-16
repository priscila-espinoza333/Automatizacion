package cl.desafio.saucedemo.steps;

import cl.desafio.saucedemo.core.DriverFactory;
import cl.desafio.saucedemo.pages.InventoryPage;
import cl.desafio.saucedemo.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginSteps {

    private LoginPage login() { return new LoginPage(DriverFactory.getDriver()); }
    private InventoryPage inventory() { return new InventoryPage(DriverFactory.getDriver()); }

    @Given("I open SauceDemo")
    public void iOpenSauceDemo() { login().open(); }

    @When("I login with user {string} and password {string}")
    public void iLogin(String user, String pass) { login().login(user, pass); }

    @Then("I should see the products page")
    public void iShouldSeeProducts() { Assert.assertTrue(inventory().isLoaded(), "Inventory not loaded"); }

    @Then("I should see the error {string}")
    public void iShouldSeeTheError(String expectedError) {
        String actual = login().getErrorMessage().trim();
        Assert.assertEquals(actual, expectedError, "Error message mismatch!");
    }
}
