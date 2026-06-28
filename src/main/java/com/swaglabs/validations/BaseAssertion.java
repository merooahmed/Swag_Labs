package com.swaglabs.validations;

import com.swaglabs.utils.WaitManger;
import com.swaglabs.utils.actions.ElementActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public abstract class BaseAssertion {
    protected final WebDriver driver;
    protected final WaitManger waitManger;
    protected ElementActions elementActions;

    protected BaseAssertion(WebDriver driver) {
        this.driver = driver;
        this.waitManger = new WaitManger(driver);
        this.elementActions = new ElementActions(driver);
    }

    protected abstract void assertTrue(boolean condition, String message);

    protected abstract void assertFalse(boolean condition, String message);

    protected abstract void assertEquals(String actual, String expected, String message);

    public void Equals(String actual, String expected, String message) {
        assertEquals(actual, expected, message);
    }
    

    protected void isElementVisible(By locator) {
        {
            boolean flag = waitManger.fluentWait().until(driver1 ->
            {
                try {
                    driver1.findElement(locator).isDisplayed();
                    return true;
                } catch (Exception e) {
                    return false;
                }
            });
            assertTrue(flag, "Element is not visible: " + locator);
        }
    }

    //verify page Url

    protected void assertPageUrl(String expectedUrl) {
        String actualUrl = driver.getCurrentUrl();
        assertEquals(actualUrl, expectedUrl, "URL does not match. Expected: " + expectedUrl + " but found: " + actualUrl);
    }

    // verify page title
    protected void assertPageTitle(String expectedTitle) {
        String actualTitle = driver.getTitle();
        assertEquals(actualTitle, expectedTitle, "Title does not match. Expected: " + expectedTitle + " but found: " + actualTitle);
    }
}