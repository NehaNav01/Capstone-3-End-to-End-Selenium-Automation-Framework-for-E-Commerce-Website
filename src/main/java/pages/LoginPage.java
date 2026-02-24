package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    By signInBtn = By.id("signin");
    By userNameInput = By.id("react-select-2-input");
    By passwordInput = By.id("react-select-3-input");
    By loginBtn = By.id("login-btn");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openLoginForm() {
        wait.until(ExpectedConditions.elementToBeClickable(signInBtn)).click();
    }

    public void login(String user, String pass) {
        openLoginForm();

        // Username
        WebElement username = wait.until(ExpectedConditions.elementToBeClickable(userNameInput));
        username.sendKeys(user);
        username.sendKeys(Keys.ENTER);

        // Password
        WebElement password = wait.until(ExpectedConditions.elementToBeClickable(passwordInput));
        password.sendKeys(pass);
        password.sendKeys(Keys.ENTER);

        // Click Login
        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
    }
}