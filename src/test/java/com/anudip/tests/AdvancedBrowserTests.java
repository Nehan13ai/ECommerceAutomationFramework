
package com.anudip.tests;

import java.time.Duration;
import java.util.Set;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import org.openqa.selenium.By;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.anudip.base.BaseTest;

public class AdvancedBrowserTests extends BaseTest {

    @Test
    public void verifyJavaScriptAlert() {

        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        driver.findElement(
            By.xpath("//button[text()='Click for JS Alert']")
        ).click();

        Alert alert = driver.switchTo().alert();

        assertEquals("I am a JS Alert", alert.getText());

        alert.accept();

        String result = driver.findElement(By.id("result")).getText();

        assertEquals("You successfully clicked an alert", result);

        System.out.println("JavaScript Alert Test Passed");
    }

    @Test
    public void verifyJavaScriptPrompt() {

        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        driver.findElement(
            By.xpath("//button[text()='Click for JS Prompt']")
        ).click();

        Alert alert = driver.switchTo().alert();

        alert.sendKeys("Selenium Testing");
        alert.accept();

        String result = driver.findElement(By.id("result")).getText();

        assertEquals("You entered: Selenium Testing", result);

        System.out.println("JavaScript Prompt Test Passed");
    }

    @Test
    public void verifyMultipleWindows() {

        driver.get("https://the-internet.herokuapp.com/windows");

        String parentWindow = driver.getWindowHandle();

        driver.findElement(By.linkText("Click Here")).click();

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        Set<String> windows = driver.getWindowHandles();

        for (String window : windows) {

            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }

        assertEquals("New Window", driver.findElement(By.tagName("h3")).getText());

        driver.close();

        driver.switchTo().window(parentWindow);

        System.out.println("Multiple Windows Test Passed");
    }

    @Test
    public void verifyFrameText() {

        driver.get("https://the-internet.herokuapp.com/iframe");

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        wait.until(
            ExpectedConditions.frameToBeAvailableAndSwitchToIt("mce_0_ifr")
        );

        WebElement frameBody = driver.findElement(By.id("tinymce"));

        String frameText = frameBody.getText();

        assertTrue(frameText.contains("Your content goes here"));

        driver.switchTo().defaultContent();

        System.out.println("Frame Test Passed");
    }
}
