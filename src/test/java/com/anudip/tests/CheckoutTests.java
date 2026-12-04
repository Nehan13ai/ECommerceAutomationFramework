
package com.anudip.tests;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import com.anudip.base.BaseTest;
import com.anudip.pages.LoginPage;
import com.anudip.pages.CartPage;
import com.anudip.pages.CheckoutPage;

public class CheckoutTests extends BaseTest {

    public void prepareCheckout() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        CartPage cartPage = new CartPage(driver);
        cartPage.addBackpackToCart();
        cartPage.openCart();
    }

    @Test
    public void verifySuccessfulCheckout() {

        prepareCheckout();

        CheckoutPage checkout = new CheckoutPage(driver);

        checkout.clickCheckout();

        checkout.enterCustomerDetails(
            "Neha", "Nala", "586101"
        );

        checkout.clickContinue();
        checkout.clickFinish();

        assertEquals(
            "Thank you for your order!",
            checkout.getCompleteMessage()
        );

        System.out.println("Successful Checkout Test Passed");
    }

    @Test
    public void verifyCheckoutWithoutFirstName() {

        prepareCheckout();

        CheckoutPage checkout = new CheckoutPage(driver);

        checkout.clickCheckout();

        checkout.enterCustomerDetails(
            "", "Nala", "586101"
        );

        checkout.clickContinue();

        assertEquals(
            "Error: First Name is required",
            checkout.getErrorMessage()
        );

        System.out.println("Checkout Validation Test Passed");
    }
}
