
package com.anudip.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.anudip.utilities.WaitUtility;

public class CartPage {

    WebDriver driver;

    // Locators
    By addBackpackButton =
            By.id("add-to-cart-sauce-labs-backpack");

    By shoppingCartIcon =
            By.className("shopping_cart_link");

    By cartItem =
            By.className("cart_item");

    By productName =
            By.className("inventory_item_name");

    By removeBackpackButton =
            By.id("remove-sauce-labs-backpack");

    // Constructor
    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    // Add backpack to cart
    public void addBackpackToCart() {
        WaitUtility.waitForClickability(driver, addBackpackButton)
                   .click();
    }

    // Get cart badge count
    public String getCartCount() {
        return driver.findElement(
                By.className("shopping_cart_badge")
        ).getText();
    }

    // Open shopping cart
    public void openCart() {
        WaitUtility.waitForClickability(driver, shoppingCartIcon)
                   .click();
    }

    // Get number of products in cart
    public int getCartItemCount() {
        return driver.findElements(cartItem).size();
    }

    // Get product name
    public String getProductName() {
        return driver.findElement(productName).getText();
    }

    // Remove backpack
    public void removeBackpack() {
        WaitUtility.waitForClickability(driver, removeBackpackButton)
                   .click();
    }
}
