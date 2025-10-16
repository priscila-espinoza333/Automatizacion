package cl.desafio.saucedemo.pages;

import cl.desafio.saucedemo.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class InventoryPage extends BasePage {

    private final By headerTitle = By.cssSelector(".title"); // Products
    private final By sortDropdown = By.xpath("//select[contains(@class, 'product_sort_container')]");
    private final By priceElements = By.cssSelector(".inventory_item_price");
    private final By cartLink = By.id("shopping_cart_container");

    public InventoryPage(WebDriver driver) { super(driver); }

    public boolean isLoaded() {
        waitUrlContains("inventory");
        return waitVisible(headerTitle).isDisplayed();
    }

    public void sortBy(String optionText) {
        WebElement dropdown = waitClickable(sortDropdown);
        dropdown.click();
        dropdown.findElement(By.xpath(".//option[normalize-space()='" + optionText + "']")).click();
        waitVisible(priceElements);
    }

    public List<Double> getProductPrices() {
        List<WebElement> elements = wait.until(d -> d.findElements(priceElements));
        return elements.stream()
                .map(e -> e.getText().replace("$", "").trim())
                .map(Double::parseDouble)
                .collect(Collectors.toList());
    }

    public void addToCartByName(String productName) {
        // add/remove
        By addBtn = By.xpath("//div[contains(@class,'inventory_item_name') and normalize-space(text())='" + productName + "']" +
                "/ancestor::div[@class='inventory_item']//button[contains(@id,'add-to-cart')]");
        WebElement btn = waitClickable(addBtn);
        btn.click();
    }

    public void openCart() {
        click(cartLink);
        waitUrlContains("cart");
    }
}
