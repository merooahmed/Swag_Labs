package com.swaglabs.pages.components;

import com.swaglabs.drivers.GUIDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CheckoutOverViewPage {
    private GUIDriver driver;

    public CheckoutOverViewPage(GUIDriver driver) {
        this.driver = driver;
    }

    private final By finish = By.id("finish");

    @Step("click finish in overview page")
    public CheckoutCompletePage clickFinishButton() {
        driver.element().click(finish);
        return new CheckoutCompletePage(driver);
    }
}
