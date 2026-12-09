package com.Mobile.Utilities;



import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import io.appium.java_client.android.AndroidDriver;

public class ScreenshotUtils {

    public static void capture(
            AndroidDriver driver, String testName) {

        try {
            File source = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            Path folder = Path.of("screenshots");

            Files.createDirectories(folder);

            Path destination = folder.resolve(
                    testName + ".png");

            Files.copy(
                    source.toPath(),
                    destination,
                    StandardCopyOption.REPLACE_EXISTING);

            System.out.println(
                    "Screenshot saved: " + destination);

        } catch (Exception e) {
            System.out.println(
                    "Screenshot error: " + e.getMessage());
        }
    }
}

