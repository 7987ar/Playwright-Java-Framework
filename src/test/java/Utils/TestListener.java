package Utils;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;

import Base.BaseTest;

public class TestListener extends BaseTest implements ITestListener {

    ExtentReports extent = ExtentManager.getReport();
    ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.fail("Test Failed");

        String base64 = ScreenshotUtil.takeScreenshot(page);
        test.fail("Screenshot below",
                MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build());
    }

    @Override
    public void onFinish(org.testng.ITestContext context) {
        extent.flush();
    }
}