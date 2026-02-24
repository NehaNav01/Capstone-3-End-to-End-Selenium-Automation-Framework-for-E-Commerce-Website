package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    By cartIcon = By.cssSelector("div.bag");
    By cartCount = By.cssSelector("span.bag__quantity");
    By removeBtn = By.xpath("//div[contains(@class,'shelf-item__del')]");
    By checkoutBtn = By.xpath("//div[contains(@class,'buy-btn')]");    
    public CartPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public int getCartCount() {
        String count = wait.until(ExpectedConditions.visibilityOfElementLocated(cartCount)).getText();
        return Integer.parseInt(count);
    }
    
    

    public void openCart() {
        WebElement cart = wait.until(ExpectedConditions.elementToBeClickable(cartIcon));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", cart);
    }
    
    

    public void removeItem() {
        openCart();
        wait.until(ExpectedConditions.elementToBeClickable(removeBtn)).click();
    }

    public void checkout() {
        openCart();
        WebElement checkout = wait.until(ExpectedConditions.elementToBeClickable(checkoutBtn));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkout);
    }
}