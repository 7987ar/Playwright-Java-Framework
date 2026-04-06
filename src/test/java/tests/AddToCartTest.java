package tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import Utils.ScreenshotUtil;
import Base.BaseTest;
import Pages.Addtocart;
import Pages.LoginPage;
import Utils.ConfigReader;
import Utils.ExcelUtil;

@Listeners(Utils.TestListener.class)

public class AddToCartTest extends BaseTest {

    @Test
    public void addToCartTest() {

        ConfigReader config = new ConfigReader();

        // Login
        LoginPage loginPage = new LoginPage(page);
    //    loginPage.login(config.getProperty("username"), config.getProperty("password"));
        
        loginPage.login(
        	    ExcelUtil.getData(1, 0),
        	    ExcelUtil.getData(1, 1)
        	);

        // Add to cart
        Addtocart homePage = new Addtocart(page);
        homePage.addProductToCart();
        homePage.goToCart();

        System.out.println("Product added to cart successfully - updated by branch");
        System.out.println("Branch testing in progress");
        System.out.println("Practicing Git branch changes");
      //  public static String takeScreenshot(Page page)
        
   
        
     //   Assert.assertTrue(false); // this is use for forcefully failed testcase
        
    }
}