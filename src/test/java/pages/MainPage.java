package pages;

import elements.ProductCard;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class MainPage extends BasePage {

    private final By products =
            By.className("inventory_item");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    public List<ProductCard> getProducts() {

        List<WebElement> elements =
                driver.findElements(products);

        return elements.stream()
                .map(ProductCard::new)
                .collect(Collectors.toList());
    }

    public ProductCard getProductByTitle(String title) {

        return getProducts()
                .stream()
                .filter(product ->
                        product.getTitle().equals(title))
                .findFirst()
                .orElseThrow();
    }
}
