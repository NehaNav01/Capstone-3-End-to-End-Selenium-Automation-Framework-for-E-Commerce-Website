package tests;

import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test(description = "Login with valid credentials")
    public void validLoginTest() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(
                prop.getProperty("username"),
                prop.getProperty("password")
        );
    }

    @Test(description = "Login with invalid credentials")
    public void invalidLoginTest() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("wrongUser", "wrongPass");
    }

    @Test(description = "Login with empty credentials")
    public void emptyLoginTest() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("", "");   
    }
}