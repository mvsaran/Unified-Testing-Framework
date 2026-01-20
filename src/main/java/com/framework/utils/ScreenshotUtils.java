package com.framework.utils;

import com.framework.driver.DriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Screenshot utility for capturing test evidence
 */
public class ScreenshotUtils {
    private static final ConfigReader config = ConfigReader.getInstance();

    public static String captureScreenshot(String testName) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String screenshotName = testName + "_" + timestamp + ".png";
        String screenshotPath = config.getProperty("screenshot.path", "test-output/screenshots");

        try {
            // Create directory if not exists
            File directory = new File(screenshotPath);
            if (!directory.exists()) {
                directory.mkdirs();
            }

            // Capture screenshot
            TakesScreenshot ts = (TakesScreenshot) DriverManager.getDriver();
            File source = ts.getScreenshotAs(OutputType.FILE);
            File destination = new File(screenshotPath + File.separator + screenshotName);
            FileHandler.copy(source, destination);

            return destination.getAbsolutePath();
        } catch (IOException e) {
            throw new RuntimeException("Failed to capture screenshot: " + e.getMessage());
        }
    }
}
