
package com.anudip.tests;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import com.anudip.base.BaseTest;

public class BrowserLaunchTest extends BaseTest {

    @Test
    public void verifySauceDemoOpens() {

        // Get the website title
        String actualTitle = driver.getTitle();

        // Display the title
        System.out.println("Website Title: " + actualTitle);

        // Verify the website title
        assertEquals("Swag Labs", actualTitle);
    }
}
