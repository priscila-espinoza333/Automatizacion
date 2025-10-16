package cl.desafio.saucedemo.pages;

import cl.desafio.saucedemo.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {
    private final By checkoutBtn = By.id("checkout");

    public CartPage(WebDriver driver) { super(driver); }

    public boolean isLoaded() {
        waitUrlContains("cart");
        return true;
    }

    public void clickCheckout() {
        click(checkoutBtn);
        waitUrlContains("checkout-step-one");
    }
}
