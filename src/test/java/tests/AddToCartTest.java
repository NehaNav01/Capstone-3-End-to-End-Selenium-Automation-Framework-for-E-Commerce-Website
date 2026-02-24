package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.ProductPage;

public class AddToCartTest extends BaseTest {

    @Test
    public void addSingleItem() {
        ProductPage pp = new ProductPage(driver);
        pp.addItemToCart(1);

        CartPage cp = new CartPage(driver);
        Assert.assertEquals(cp.getCartCount(), 1, "Cart count mismatch!");
    }

    @Test
    public void addMultipleItems() {
        ProductPage pp = new ProductPage(driver);
        pp.addItemToCart(1);
        pp.addItemToCart(2);

        CartPage cp = new CartPage(driver);
        Assert.assertTrue(cp.getCartCount() >= 2, "Cart count not updated!");
    }

    @Test
    public void removeItemFromCart() {
        ProductPage pp = new ProductPage(driver);
        pp.addItemToCart(1);

        CartPage cp = new CartPage(driver);
        cp.openCart();    
        cp.removeItem();

        Assert.assertEquals(cp.getCartCount(), 0, "Item not removed!");
    }
}