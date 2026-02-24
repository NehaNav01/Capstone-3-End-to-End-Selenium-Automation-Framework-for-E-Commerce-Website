package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class CheckoutPage {

    WebDriver driver;
    WebDriverWait wait;

    By firstName = By.id("firstNameInput");
    By lastName = By.id("lastNameInput");
    By address = By.id("addressLine1Input");
    By buyNowBtn = By.cssSelector("div.buy-btn");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterDetails() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys("Neha");
        driver.findElement(lastName).sendKeys("Sharma");
        driver.findElement(address).sendKeys("Delhi, India");
    }

    public void placeOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(buyNowBtn)).click();
    }
}