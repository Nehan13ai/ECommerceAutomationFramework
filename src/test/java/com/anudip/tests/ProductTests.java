
package com.anudip.tests;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.anudip.base.BaseTest;
import com.anudip.pages.LoginPage;
import com.anudip.pages.ProductsPage;
import com.anudip.utilities.ScreenshotUtility;

public class ProductTests extends BaseTest {

    // Login before testing products
    public void loginToApplication() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(
                "standard_user",
                "secret_sauce"
        );
    }

    // Test 1: Verify product count
    @Test
    public void verifyProductCount() {

        loginToApplication();

        ProductsPage productsPage = new ProductsPage(driver);

        int count = productsPage.getProductCount();

        System.out.println("Total Products: " + count);

        Assertions.assertEquals(6, count);

        // Capture screenshot
        ScreenshotUtility.captureScreenshot(
                driver,
                "ProductCountTest"
        );
    }

    // Test 2: Verify product names
    @Test
    public void verifyProductNamesDisplayed() {

        loginToApplication();

        ProductsPage productsPage = new ProductsPage(driver);

        List<WebElement> products =
                productsPage.getProductNames();

        Assertions.assertEquals(6, products.size());

        for (WebElement product : products) {

            Assertions.assertTrue(product.isDisplayed());

            System.out.println(
                    "Product Name: " + product.getText()
            );
        }

        ScreenshotUtility.captureScreenshot(
                driver,
                "ProductNamesTest"
        );
    }

    // Test 3: Verify price sorting
    @Test
    public void verifyPriceSortingLowToHigh() {

        loginToApplication();

        ProductsPage productsPage = new ProductsPage(driver);

        productsPage.sortByPriceLowToHigh();

        List<WebElement> prices =
                productsPage.getProductPrices();

        double previousPrice = 0;

        for (WebElement priceElement : prices) {

            String priceText = priceElement.getText()
                    .replace("$", "");

            double currentPrice = Double.parseDouble(priceText);

            System.out.println("Product Price: $" + currentPrice);

            Assertions.assertTrue(
                    currentPrice >= previousPrice,
                    "Products are not sorted by price!"
            );

            previousPrice = currentPrice;
        }

        ScreenshotUtility.captureScreenshot(
                driver,
                "PriceSortingTest"
        );
    }
}
