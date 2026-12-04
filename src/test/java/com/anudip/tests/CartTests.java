
package com.anudip.tests;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import com.anudip.base.BaseTest;
import com.anudip.pages.LoginPage;
import com.anudip.pages.CartPage;

public class CartTests extends BaseTest {

    public void loginToApplication() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
    }

    @Test
    public void verifyAddProductToCart() {

        loginToApplication();

        CartPage cartPage = new CartPage(driver);

        cartPage.addBackpackToCart();

        assertEquals("1", cartPage.getCartCount());

        System.out.println("Add Product Test Passed");
    }

    @Test
    public void verifyProductInCart() {

        loginToApplication();

        CartPage cartPage = new CartPage(driver);

        cartPage.addBackpackToCart();
        cartPage.openCart();

        assertEquals(1, cartPage.getCartItemCount());

        assertEquals(
            "Sauce Labs Backpack",
            cartPage.getProductName()
        );

        System.out.println("Product Verification Test Passed");
    }

    @Test
    public void verifyRemoveProductFromCart() {

        loginToApplication();

        CartPage cartPage = new CartPage(driver);

        cartPage.addBackpackToCart();
        cartPage.openCart();

        cartPage.removeBackpack();

        assertEquals(0, cartPage.getCartItemCount());

        System.out.println("Remove Product Test Passed");
    }
}
