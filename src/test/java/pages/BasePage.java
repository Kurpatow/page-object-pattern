package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BasePage {

    protected WebDriver driver;

    private final By cartButton =
            By.className("shopping_cart_link");

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    public CartPage openCart() {
        driver.findElement(cartButton).click();
        return new CartPage(driver);
    }
}
