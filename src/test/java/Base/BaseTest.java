package Base;

import com.microsoft.playwright.*;

import Utils.ConfigReader;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    public Playwright playwright;
    public Browser browser;
    public static Page page;

    @BeforeMethod
    public void setUp() {
        playwright = Playwright.create();

        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );
     //   page.navigate("https://www.saucedemo.com/");
        page = browser.newPage();
        ConfigReader config = new ConfigReader();
        page.navigate(config.getProperty("baseURL"));
    }

    @AfterMethod
    public void tearDown() {
        browser.close();
        playwright.close();
    }
}

//In real projects, OTP is usually bypassed using backend APIs, test environments, or mocked services. For demo sites like SauceDemo, OTP is not required.