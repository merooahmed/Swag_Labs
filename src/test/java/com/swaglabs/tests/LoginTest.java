package com.swaglabs.tests;

import com.swaglabs.drivers.GUIDriver;
import com.swaglabs.pages.components.LoginPage;
import com.swaglabs.utils.actions.BrowserActions;
import com.swaglabs.utils.dataReader.PropertyReader;
import org.junit.jupiter.api.DisplayName;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.security.PublicKey;

public class LoginTest extends BaseTest {


    //tests

    @Test
    public void validLoginTC() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.
                enterUsername(testData.getJsonData("validUsername")).
                enterPassword(testData.getJsonData("validPassword")).
                clickLoginButton();
        loginPage.verifyLoginSuccessfully(PropertyReader.
                getProperty("homeURL"));
    }

    @Test
    @DisplayName("user can not login with invalid username and password")
    public void invalidLoginTC() {
        LoginPage loginPage = new LoginPage(driver);


        loginPage.
                enterUsername(testData.getJsonData("invalidUsername")).
                enterPassword(testData.getJsonData("invalidPassword")).
                clickLoginButton();
        loginPage.verifyErrorMsg(testData.getJsonData("errorMsg"));
    }


    @Test
    @DisplayName("user can not login with invalid username ")
    public void LoginWithCapitalUsernameTC() {
        LoginPage loginPage = new LoginPage(driver);


        loginPage.
                enterUsername(testData.getJsonData("capitalUsername")).
                enterPassword(testData.getJsonData("validPassword")).
                clickLoginButton();
        loginPage.verifyErrorMsg(testData.getJsonData("errorMsg"));
    }

    @Test
    @DisplayName("user can not login with invalid password ")
    public void LoginWithCapitalPasswordTC() {
        LoginPage loginPage = new LoginPage(driver);


        loginPage.
                enterUsername(testData.getJsonData("validUsername")).
                enterPassword(testData.getJsonData("capitalPassword")).
                clickLoginButton();
        loginPage.verifyErrorMsg(testData.getJsonData("errorMsg"));
    }


    @Test
    public void emptyFieldsLoginTC() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.clickLoginButton();
        loginPage.verifyErrorMsg(testData.getJsonData("emptyErrorMSg"));
    }

    @Test
    public void LoginWithEmptyUsernameTC() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterPassword(testData.getJsonData("validPassword")).clickLoginButton();
        loginPage.verifyErrorMsg(testData.getJsonData("emptyUsernameErrorMSg"));
    }

    @Test
    public void LoginWithEmptyPasswordTC() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername(testData.getJsonData("validUsername")).clickLoginButton();
        loginPage.verifyErrorMsg(testData.getJsonData("emptyPasswordErrorMSg"));
    }


    //configuration
    @BeforeMethod
    public void setUp() {
        driver = new GUIDriver();
        new BrowserActions(driver.get()).navigateTo("https://www.saucedemo.com/");

    }

    @AfterMethod
    void tearDown() {
        driver.quitDriver();
    }
}
