package Utils;

import com.microsoft.playwright.Page;

import java.nio.file.Paths;

public class ScreenshotUtil {

	public static String takeScreenshot(Page page) {
	    byte[] screenshot = page.screenshot(new Page.ScreenshotOptions().setFullPage(true));
	    return java.util.Base64.getEncoder().encodeToString(screenshot);
	
        
    }
}