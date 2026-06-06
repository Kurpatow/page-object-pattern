package elements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class ProductCard {

    private final WebElement root;

    private final By title =
            By.className("inventory_item_name");

    private final By price =
            By.className("inventory_item_price");

    private final By addToCartButton =
            By.tagName("button");

    public ProductCard(WebElement root) {
        this root = root;
    }

    public String getTitle() {
        return root.findElement(title).getText();
    }

    public String getPrice() {
        return root.findElement(price).getText();
    }

    public void addToCart() {
        root.findElement(addToCartButton).click();
    }
}
