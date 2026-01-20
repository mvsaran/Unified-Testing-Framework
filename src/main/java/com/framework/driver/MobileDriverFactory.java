package com.framework.driver;

import com.framework.utils.ConfigReader;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

/**
 * Factory Pattern for creating Appium Driver instances
 * Supports Android and iOS platforms
 */
public class MobileDriverFactory {
    private static final ConfigReader config = ConfigReader.getInstance();

    public static AppiumDriver createMobileDriver() {
        String platform = config.getProperty("mobile.platform", "android").toLowerCase();
        AppiumDriver driver;

        try {
            switch (platform) {
                case "ios":
                    driver = createIOSDriver();
                    break;
                case "android":
                default:
                    driver = createAndroidDriver();
                    break;
            }

            driver.manage().timeouts().implicitlyWait(
                    Duration.ofSeconds(config.getIntProperty("implicit.wait")));

            return driver;
        } catch (MalformedURLException e) {
            throw new RuntimeException("Failed to create mobile driver: " + e.getMessage());
        }
    }

    private static AndroidDriver createAndroidDriver() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName(config.getProperty("mobile.device.name"));
        options.setAutomationName(config.getProperty("mobile.automation.name"));
        options.setAppPackage(config.getProperty("mobile.app.package"));
        options.setAppActivity(config.getProperty("mobile.app.activity"));

        return new AndroidDriver(new URL("http://localhost:4723"), options);
    }

    private static IOSDriver createIOSDriver() throws MalformedURLException {
        XCUITestOptions options = new XCUITestOptions();
        options.setDeviceName(config.getProperty("mobile.device.name"));
        options.setAutomationName("XCUITest");
        options.setBundleId(config.getProperty("mobile.app.package"));

        return new IOSDriver(new URL("http://localhost:4723"), options);
    }
}
