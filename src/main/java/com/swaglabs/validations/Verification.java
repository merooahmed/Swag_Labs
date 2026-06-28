package com.swaglabs.validations;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import java.util.List;

//hard assertion
public class Verification extends BaseAssertion {
    public Verification(WebDriver driver) {
        super(driver);
    }

    @Override
    protected void assertTrue(boolean condition, String message) {
        Assert.assertTrue(condition, message);
    }

    @Override
    protected void assertFalse(boolean condition, String message) {
        Assert.assertFalse(condition, message);
    }

    @Override
    public void assertEquals(String actual, String expected, String message) {
        Assert.assertEquals(actual, expected, message);

    }


    public void assertTwoListsEqual(List<Double> actual, List<Double> expected, String message) {
        Assert.assertEquals(actual, expected, message);
    }

    public void assertTwoProductsNames(List<String> actual, List<String> expected, String message) {
        Assert.assertEquals(actual, expected, message);
    }


}
