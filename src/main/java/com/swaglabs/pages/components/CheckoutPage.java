package com.swaglabs.pages.components;

import com.swaglabs.drivers.GUIDriver;
import com.swaglabs.utils.dataReader.JsonReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CheckoutPage {
    private GUIDriver driver;

    public CheckoutPage(GUIDriver driver) {
        this.driver = driver;
    }

    private final By firstNameField = By.id("first-name");
    private final By lastNameField = By.id("last-name");
    private final By postalCodeField = By.id("postal-code");
    private final By continueButton = By.id("continue");

    @Step("Fill checkout Data")
    public CheckoutPage fillCheckoutData(String firstname, String lastname, String postalcode) {
        driver.element().type(firstNameField, firstname);
        driver.element().type(lastNameField, lastname);
        driver.element().type(postalCodeField, postalcode);
        return this;
    }

    @Step(" continue to overview page")
    public CheckoutOverViewPage continueToOverViewPage() {
        driver.element().click(continueButton);
        return new CheckoutOverViewPage(driver);
    }
    

}
