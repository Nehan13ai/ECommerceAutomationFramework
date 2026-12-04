
package com.anudip.tests;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import com.anudip.base.BaseTest;
import com.anudip.pages.LoginPage;

public class LoginTests extends BaseTest {

    @Test
    public void validLoginTest() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("standard_user", "secret_sauce");

        String actualUrl = driver.getCurrentUrl();

        assertEquals(
            "https://www.saucedemo.com/inventory.html",
            actualUrl
        );

        System.out.println("Valid Login Test Passed");
    }

    @Test
    public void invalidLoginTest() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("wrong_user", "wrong_password");

        String actualError = driver.findElement(
            org.openqa.selenium.By.cssSelector("[data-test='error']")
        ).getText();

        assertEquals(
            "Epic sadface: Username and password do not match any user in this service",
            actualError
        );

        System.out.println("Invalid Login Test Passed");
    }

    @Test
    public void emptyLoginTest() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("", "");

        String actualError = driver.findElement(
            org.openqa.selenium.By.cssSelector("[data-test='error']")
        ).getText();

        assertEquals(
            "Epic sadface: Username is required",
            actualError
        );

        System.out.println("Empty Login Test Passed");
    }
}
