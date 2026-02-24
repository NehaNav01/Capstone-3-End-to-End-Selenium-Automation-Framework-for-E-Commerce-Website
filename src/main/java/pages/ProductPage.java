package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProductPage {

    WebDriver driver;
    WebDriverWait wait;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Add item by index (1 = first product)
    public void addItemToCart(int index) {
    	By addBtn = By.xpath("(//div[@class='shelf-item__buy-btn'])[" + index + "]");
    	wait.until(ExpectedConditions.elementToBeClickable(addBtn)).click();
    }
}