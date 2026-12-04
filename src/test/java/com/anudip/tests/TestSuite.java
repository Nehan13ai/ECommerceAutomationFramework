
package com.anudip.tests;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
    LoginTests.class,
    ProductTests.class,
    CartTests.class,
    CheckoutTests.class,
    AdvancedBrowserTests.class
})
public class TestSuite {

}
