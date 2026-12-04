
package com.anudip.base;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BaseTest {

    protected WebDriver driver;

    @BeforeEach
    public void setUp() {

        // Configure Brave Browser
        ChromeOptions options = new ChromeOptions();

        options.setBinary(
            "C:\\Users\\nehan\\AppData\\Local\\BraveSoftware\\Brave-Browser\\Application\\brave.exe"
        );

        // Launch Brave Browser
        driver = new ChromeDriver(options);

        // Maximize browser window
        driver.manage().window().maximize();

        // Open SauceDemo website
        driver.get("https://www.saucedemo.com/");
    }

    @AfterEach
    public void tearDown() {

        // Close browser after test execution
        if (driver != null) {
            driver.quit();
        }
    }
}
