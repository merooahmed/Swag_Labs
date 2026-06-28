package com.swaglabs.pages.components;

import com.swaglabs.drivers.GUIDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CheckoutCompletePage {
    private GUIDriver driver;

    public CheckoutCompletePage(GUIDriver driver) {
        this.driver = driver;
    }

    private final By pageTitle = By.className("title");

    @Step("Check out Completed successfully")
    public CheckoutCompletePage verifyCompleteCheckout(String expectedTitle) {
        String actualTitle = driver.element().getText(pageTitle);
        driver.verification().Equals(actualTitle, expectedTitle, "Checkout complete title mismatch: expected '" + expectedTitle + "' but got '" + actualTitle + "'");
        return this;
    }

    @Step("Checkout with empty cart")
    public CheckoutCompletePage verifyEmptyCart(String expectedErrorMsg) {
        String actualTitle = driver.element().getText(pageTitle);
        driver.verification().Equals(actualTitle, expectedErrorMsg, "Empty cart title mismatch: expected '" + expectedErrorMsg + "' but got '" + actualTitle + "'");
        return this;
    }
}
