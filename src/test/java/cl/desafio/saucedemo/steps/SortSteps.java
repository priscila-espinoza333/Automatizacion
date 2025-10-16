package cl.desafio.saucedemo.steps;

import cl.desafio.saucedemo.core.DriverFactory;
import cl.desafio.saucedemo.pages.InventoryPage;
import cl.desafio.saucedemo.pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import java.util.List;

public class SortSteps {

    private final LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
    private final InventoryPage inventoryPage = new InventoryPage(DriverFactory.getDriver());

    @And("I sort products by {string}")
    public void iSortProductsBy(String sortOption) {
        inventoryPage.sortBy(sortOption);
    }

    @Then("the products should be sorted by price from high to low")
    public void verifyPricesAreSortedHighToLow() {
        List<Double> prices = inventoryPage.getProductPrices();

        List<Double> sorted = prices.stream()
                .sorted((a, b) -> Double.compare(b, a))
                .toList();

        Assert.assertEquals(prices, sorted,
                " The products are not sorted from high to low!");

        try {
            Thread.sleep(10000); // espera 2 segundos
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }
}
