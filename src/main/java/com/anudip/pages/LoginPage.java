
package com.anudip.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.anudip.utilities.WaitUtility;

public class LoginPage {

    WebDriver driver;

    // Locators
    By usernameField = By.id("user-name");
    By passwordField = By.id("password");
    By loginButton = By.id("login-button");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Enter username
    public void enterUsername(String username) {
        WaitUtility.waitForVisibility(driver, usernameField)
                   .sendKeys(username);
    }

    // Enter password
    public void enterPassword(String password) {
        WaitUtility.waitForVisibility(driver, passwordField)
                   .sendKeys(password);
    }

    // Click login button
    public void clickLogin() {
        WaitUtility.waitForClickability(driver, loginButton)
                   .click();
    }

    // Perform complete login
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
}
