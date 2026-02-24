package tests;

import org.testng.annotations.Test;
import pages.ProductPage;
import pages.CartPage;

public class CheckoutTest extends BaseTest {

    @Test
    public void checkoutWithItems() {

        ProductPage pp = new ProductPage(driver);
        pp.addItemToCart(1);

        CartPage cp = new CartPage(driver);
        cp.checkout();
    }
}