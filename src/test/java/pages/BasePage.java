package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    private final By cartButton =
            By.className("shopping_cart_link");

    public BasePage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10));
    }

    protected WebElement waitVisible(By locator) {

        return wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(locator));
    }

    public CartPage openCart() {

        waitVisible(cartButton).click();

        return new CartPage(driver);
    }
}