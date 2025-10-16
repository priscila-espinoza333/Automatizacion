package cl.desafio.saucedemo.pages;

import cl.desafio.saucedemo.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutOverviewPage extends BasePage {
    private final By finishBtn = By.id("finish");
    private final By summaryContainer = By.id("checkout_summary_container");

    public CheckoutOverviewPage(WebDriver driver) { super(driver); }

    public boolean isLoaded() {
        return waitVisible(summaryContainer).isDisplayed();
    }

    public void finish() {
        click(finishBtn);
        waitUrlContains("checkout-complete");
    }
}
