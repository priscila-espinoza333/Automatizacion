package cl.desafio.saucedemo.pages;

import cl.desafio.saucedemo.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CheckoutInfoPage extends BasePage {
    private final By firstName = By.id("first-name");
    private final By lastName  = By.id("last-name");
    private final By postal    = By.id("postal-code");
    private final By continueBtn = By.id("continue");

    public CheckoutInfoPage(WebDriver driver) { super(driver); }

    public boolean isLoaded() {
        return waitVisible(firstName).isDisplayed();
    }

    public void fillAndContinue(String f, String l, String z) {

        WebElement first = waitVisible(firstName);
        WebElement last  = waitVisible(lastName);
        WebElement post  = waitVisible(postal);

        first.sendKeys(f);
        last.sendKeys(l);
        post.sendKeys(z);

        click(continueBtn);
        waitUrlContains("checkout-step-two");
    }

}
