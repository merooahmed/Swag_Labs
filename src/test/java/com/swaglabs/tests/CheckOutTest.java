package com.swaglabs.tests;

import com.swaglabs.drivers.GUIDriver;
import com.swaglabs.pages.components.CartPage;
import com.swaglabs.pages.components.HomePage;
import com.swaglabs.pages.components.LoginPage;
import com.swaglabs.utils.actions.BrowserActions;
import com.swaglabs.utils.dataReader.PropertyReader;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CheckOutTest extends BaseTest {


    @Test
    public void verifyCheckoutFunctionalityTC() {
        HomePage homePage = new HomePage(driver);
        homePage.addProductsToCart().navigateToCartPage();
        CartPage cartPage = new CartPage(driver);
        cartPage.NavigateToCheckout()
                .fillCheckoutData(checkoutData.getJsonData("firstName"), checkoutData.getJsonData("lastName"), checkoutData.getJsonData("postalCode")).
                continueToOverViewPage().clickFinishButton().verifyCompleteCheckout("Checkout: Complete!");
    }


    @Test
    public void CheckoutwithEmptyCart() {
        HomePage homePage = new HomePage(driver);
        homePage.handleChromePopup().navigateToCartPage();
        CartPage cartPage = new CartPage(driver);
        cartPage.NavigateToCheckout().fillCheckoutData(checkoutData.getJsonData("firstName"), checkoutData.getJsonData("lastName"), checkoutData.getJsonData("postalCode")).
                continueToOverViewPage().clickFinishButton().verifyEmptyCart("Your cart is empty");
    }

    @Test
    public void testCheckoutWithWhitespaceOnlyData() {
        HomePage homePage = new HomePage(driver);
        homePage.addProductsToCart().navigateToCartPage();
        CartPage cartPage = new CartPage(driver);
        cartPage.NavigateToCheckout()
                .fillCheckoutData("   ", "   ", "   ")
                .continueToOverViewPage()
                .clickFinishButton()
                .verifyCompleteCheckout("you should fill checkout data first");
    }


    @BeforeMethod
    void setup() {
        driver = new GUIDriver();
        new BrowserActions(driver.get()).navigateTo(PropertyReader.getProperty("baseURL"));

        LoginPage loginPage = new LoginPage(driver);

        loginPage.
                enterUsername(testData.getJsonData("validUsername")).
                enterPassword(testData.getJsonData("validPassword")).
                clickLoginButton();
    }

    @AfterMethod
    void tearDown() {
        driver.quitDriver();
    }


}
