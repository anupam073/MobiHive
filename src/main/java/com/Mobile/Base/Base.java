
package com.Mobile.Base;

import java.net.URL;

import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.Mobile.Utilities.*;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class Base {

    // Accessible to child test classes and Page Objects
    protected AndroidDriver driver;

    private AppiumDriverLocalService service;

   
    @BeforeClass
    public void startAppiumServer() {

        service = new AppiumServiceBuilder()
                .withIPAddress("127.0.0.1")
                .usingPort(4723)
                .withArgument(() -> "--log-level", "error")
                .build();

        service.start();

        System.out.println("Appium server started successfully!");
    }

    @BeforeMethod
    public void launchApplication() throws Exception {

        ConfigReader config = new ConfigReader();


UiAutomator2Options options = new UiAutomator2Options();

options.setDeviceName(config.getProperty("deviceName"));
options.setPlatformName(config.getProperty("platformName"));
options.setAppPackage(config.getProperty("packageName"));
options.setAppActivity(config.getProperty("activityName"));
options.setAutomationName(config.getProperty("automationName"));

// Important: Prevent Appium from clearing application data
options.setNoReset(true);

// Create driver
driver = new AndroidDriver(
        new URL(service.getUrl().toString()),
        options
);

        // Create fresh driver session for every test
        driver = new AndroidDriver(
                new URL(service.getUrl().toString()),
                options);

        // No implicit wait: use explicit waits in Page Objects

        System.out.println("Application launched successfully!");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {

        // Capture screenshot only when test fails
        if (driver != null &&
                result.getStatus() == ITestResult.FAILURE) {

            ScreenshotUtils.capture(
                    driver,
                    result.getMethod().getMethodName());
        }

        // Close current driver session
        if (driver != null) {
            driver.quit();
            driver = null;

            System.out.println("Driver session stopped.");
        }
    }

    @AfterClass(alwaysRun = true)
    public void stopAppiumServer() {

        if (service != null && service.isRunning()) {
            service.stop();

            System.out.println("Appium server stopped.");
        }
    }
}
