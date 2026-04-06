package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import Utils.ScreenshotUtil;
import Base.BaseTest;
import Pages.LoginPage;
import Utils.ConfigReader;

public class LoginTest extends BaseTest {

    @Test
    public void loginTest() {

        LoginPage loginPage = new LoginPage(page);

    //    loginPage.login("standard_user", "secret_sauce");
        ConfigReader config = new ConfigReader();
        loginPage.login(config.getProperty("username"), config.getProperty("password"));

        // Validation (check URL contains inventory)
        String currentURL = page.url();

        Assert.assertTrue(currentURL.contains("inventory"), "Login Failed");

        System.out.println("Login successful");
    }
}

//I use Base class for setup, Page classes for actions, and Test classes for execution.
//I implemented validation using TestNG assertions to verify successful login.”