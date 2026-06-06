package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductDisplayed(String productName) {
        By product =
                By.xpath("//div[text()='" +
                        productName + "']");

        return driver.findElement(product)
                .isDisplayed();
    }
}
