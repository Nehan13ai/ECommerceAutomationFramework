
package com.anudip.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.anudip.utilities.WaitUtility;

public class CheckoutPage {

    WebDriver driver;

    // Locators
    By checkoutButton = By.id("checkout");

    By firstNameField = By.id("first-name");
    By lastNameField = By.id("last-name");
    By postalCodeField = By.id("postal-code");

    By continueButton = By.id("continue");
    By finishButton = By.id("finish");

    By completeMessage = By.className("complete-header");
    By errorMessage = By.cssSelector("[data-test='error']");

    // Constructor
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    // Click checkout
    public void clickCheckout() {
        WaitUtility.waitForClickability(driver, checkoutButton)
                   .click();
    }

    // Enter customer information
    public void enterCustomerDetails(
            String firstName,
            String lastName,
            String postalCode) {

        WaitUtility.waitForVisibility(driver, firstNameField)
                   .sendKeys(firstName);

        WaitUtility.waitForVisibility(driver, lastNameField)
                   .sendKeys(lastName);

        WaitUtility.waitForVisibility(driver, postalCodeField)
                   .sendKeys(postalCode);
    }

    // Continue checkout
    public void clickContinue() {
        WaitUtility.waitForClickability(driver, continueButton)
                   .click();
    }

    // Finish checkout
    public void clickFinish() {
        WaitUtility.waitForClickability(driver, finishButton)
                   .click();
    }

    // Get successful order message
    public String getCompleteMessage() {
        return WaitUtility.waitForVisibility(driver, completeMessage)
                          .getText();
    }

    // Get checkout error message
    public String getErrorMessage() {
        return WaitUtility.waitForVisibility(driver, errorMessage)
                          .getText();
    }
}
