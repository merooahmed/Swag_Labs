package com.swaglabs.pages.components;

import com.swaglabs.drivers.GUIDriver;
import com.swaglabs.utils.actions.BrowserActions;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.security.PublicKey;

public class LoginPage {
    private GUIDriver driver;

    public LoginPage(GUIDriver driver) {
        this.driver = driver;
    }

    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("h3[data-test='error']");


    @Step("Enter UserName {username} in login field")
    public LoginPage enterUsername(String username) {
        driver.element().type(usernameField, username);
        return this;
    }

    @Step("Enter password {password} in login field")
    public LoginPage enterPassword(String password) {
        driver.element().type(passwordField, password);
        return this;
    }


    @Step("Click on login button")
    public HomePage clickLoginButton() {
        driver.element().click(loginButton);
        return new HomePage(driver);
    }

    @Step("verify login successfully")
    public LoginPage verifyLoginSuccessfully(String expexted) {

        String actual = new BrowserActions(driver.get()).getCurrentUrl();
        driver.verification().Equals(actual, expexted, "Login failed: expected URL does not match actual URL");
        return this;
    }


    @Step("verify error msg for wrong credentials")
    public LoginPage verifyErrorMsg(String expected) {
        String actual = driver.browser().getErrorMSg(errorMessage);
        driver.verification().Equals(actual, expected, "Error message mismatch: expected '" + expected + "' but got '" + actual + "'");
        return this;
    }


    @Step("verify logged out successfully")
    public LoginPage verifyLoggedOutSuccessfully(String expectedUrl) {
        String actualURL = driver.browser().getCurrentUrl();
        driver.verification().Equals(actualURL, expectedUrl, "failed to logout");
        return new LoginPage(driver);
    }


}