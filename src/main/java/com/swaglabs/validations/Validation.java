package com.swaglabs.validations;

import com.swaglabs.utils.logs.LogsManger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.util.List;

//soft Assertion
public class Validation extends BaseAssertion {
    private static SoftAssert softAssert = new SoftAssert();
    public static boolean used = false;

    public Validation(WebDriver driver) {
        super(driver);
    }

    @Override
    public void assertTrue(boolean condition, String message) {
        used = true;
        softAssert.assertTrue(condition, message);
    }

    @Override
    public void assertFalse(boolean condition, String message) {
        used = true;

        softAssert.assertFalse(condition, message);
    }

    @Override
    public void assertEquals(String actual, String expected, String message) {
        if (!used) return;
        softAssert.assertEquals(actual, expected, message);
    }
    

    public static void assertAll() {
        try {
            softAssert.assertAll();

        } catch (AssertionError e) {
            LogsManger.info("Assertion Failed", e.getMessage());
            throw e;

        } finally {
            softAssert = new SoftAssert();
        }
    }


    public void assertProductsInCart(List<String> actual, List<String> expected, String message) {
        Assert.assertEquals(actual, expected, message);
    }
}
