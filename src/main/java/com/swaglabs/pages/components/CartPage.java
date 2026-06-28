package com.swaglabs.pages.components;

import com.swaglabs.drivers.GUIDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CartPage {
    private GUIDriver driver;

    public CartPage(GUIDriver driver) {
        this.driver = driver;
    }

    private final By checkoutButton = By.id("checkout");


    @Step("Navigate to check out page")
    public CheckoutPage NavigateToCheckout() {
        driver.element().click(checkoutButton);
        return new CheckoutPage(driver);
    }

    
}
