
package com.anudip.utilities;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtility {

    public static void captureScreenshot(
            WebDriver driver, String fileName) {

        try {
            Files.createDirectories(Paths.get("screenshots"));

            File source = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

            Files.copy(
                source.toPath(),
                Paths.get("screenshots", fileName + ".png"),
                StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println(
                "Screenshot saved: screenshots/" + fileName + ".png"
            );

        } catch (IOException e) {
            System.out.println("Screenshot failed: " + e.getMessage());
        }
    }
}
