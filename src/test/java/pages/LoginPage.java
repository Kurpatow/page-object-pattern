package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By usernameInput =
            By.id("user-name");

    private final By passwordInput =
            By.id("password");

    private final By loginButton =
            By.id("login-button");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage enterUsername(String username) {
        driver.findElement(usernameInput).sendKeys(username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        driver.findElement(passwordInput).sendKeys(password);
        return this;
    }

    public MainPage clickLoginButton() {
        driver.findElement(loginButton).click();
        return new MainPage(driver);
    }

    public MainPage login(String username, String password) {

        enterUsername(username);
        enterPassword(password);

        return clickLoginButton();
    }

}
