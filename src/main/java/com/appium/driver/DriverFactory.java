package com.appium.driver;

import com.appium.utils.ConfigReader;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;

import java.net.URL;

public class DriverFactory {

    public static AppiumDriver initializeDriver() throws Exception {

        String platform = ConfigReader.getProperty("platform");

        AppiumDriver driver;

        if (platform.equalsIgnoreCase("android")) {

            UiAutomator2Options options = new UiAutomator2Options();
            options.setPlatformName("Android");
            options.setDeviceName(ConfigReader.getProperty("deviceName"));
            options.setAutomationName("UiAutomator2");
            options.setApp(ConfigReader.getProperty("androidAppPath"));

            driver = new AndroidDriver(
                    new URL(ConfigReader.getProperty("appiumServer")),
                    options
            );

        } else {

            XCUITestOptions options = new XCUITestOptions();
            options.setPlatformName("iOS");
            options.setDeviceName("iPhone 15");
            options.setAutomationName("XCUITest");
            options.setApp(ConfigReader.getProperty("iosAppPath"));

            driver = new IOSDriver(
                    new URL(ConfigReader.getProperty("appiumServer")),
                    options
            );
        }

        DriverManager.setDriver(driver);

        return driver;
    }
}