package cl.desafio.saucedemo.pages;

import cl.desafio.saucedemo.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By user = By.id("user-name");
    private final By pass = By.id("password");
    private final By loginBtn = By.id("login-button");
    private final By errorMsg = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) { super(driver); }

    public LoginPage open() {
        driver.get("https://www.saucedemo.com/");
        waitVisible(user);
        return this;
    }

    public void login(String username, String password) {
        type(user, username);
        type(pass, password);
        click(loginBtn);
    }

    public String getErrorMessage() {
        return waitVisible(errorMsg).getText();
    }
}
