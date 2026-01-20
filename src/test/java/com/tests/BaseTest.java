package com.tests;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.framework.driver.DriverFactory;
import com.framework.driver.DriverManager;
import com.framework.reporting.ExtentReportManager;
import com.framework.utils.ScreenshotUtils;
import org.testng.ITestResult;
import org.testng.annotations.*;

/**
 * Base Test class for UI Tests
 * Manages driver lifecycle and reporting
 */
public class BaseTest {
    protected ExtentTest extentTest;

    @BeforeMethod
    public void setUp(ITestResult result) {
        // Create driver
        DriverManager.setDriver(DriverFactory.createDriver());

        // Create test in report
        String testName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription();
        extentTest = ExtentReportManager.createTest(testName, description);
        extentTest.log(Status.INFO, "Test Started: " + testName);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        // Log test result
        if (result.getStatus() == ITestResult.FAILURE) {
            extentTest.log(Status.FAIL, "Test Failed: " + result.getThrowable());
            String screenshotPath = ScreenshotUtils.captureScreenshot(result.getMethod().getMethodName());
            extentTest.addScreenCaptureFromPath(screenshotPath);
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            extentTest.log(Status.PASS, "Test Passed");
        } else if (result.getStatus() == ITestResult.SKIP) {
            extentTest.log(Status.SKIP, "Test Skipped: " + result.getThrowable());
        }

        // Quit driver
        DriverManager.quitDriver();
    }

    @AfterSuite
    public void afterSuite() {
        ExtentReportManager.flush();
    }
}
