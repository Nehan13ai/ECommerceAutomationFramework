
package com.anudip.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class ProductsPage {

    WebDriver driver;

    // Locators
    By productList = By.className("inventory_item");
    By productNames = By.className("inventory_item_name");
    By productPrices = By.className("inventory_item_price");
    By sortDropdown = By.className("product_sort_container");

    // Constructor
    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    // Get total number of products
    public int getProductCount() {
        return driver.findElements(productList).size();
    }

    // Get all product names
    public List<WebElement> getProductNames() {
        return driver.findElements(productNames);
    }

    // Get all product prices
    public List<WebElement> getProductPrices() {
        return driver.findElements(productPrices);
    }

    // Sort products by price: low to high
    public void sortByPriceLowToHigh() {

        Select select = new Select(
            driver.findElement(sortDropdown)
        );

        select.selectByValue("lohi");
    }
}
