package tests;

import elements.ProductCard;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.CartPage;
import pages.LoginPage;
import pages.MainPage;

public class AddToCartTest {

    @Test
    public void addProductToCartTest() {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        try {
            LoginPage loginPage =
                    new LoginPage(driver);

            MainPage mainPage =
                    loginPage.login(
                            "standard_user",
                            "secret_sauce");

            String productName = "Sauce Labs Backpack";

            ProductCard product =
                    mainPage.getProductByTitle(productName);

            product.addToCart();

            CartPage cartPage = mainPage.openCart();

            Assertions.assertTrue(
                    cartPage.isProductDisplayed(productName));

        } finally {
            driver.quit();
        }
    }
}
