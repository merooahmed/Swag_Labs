package com.swaglabs.tests;

import com.swaglabs.drivers.GUIDriver;
import com.swaglabs.pages.components.HomePage;
import com.swaglabs.pages.components.LoginPage;
import com.swaglabs.utils.actions.BrowserActions;
import com.swaglabs.utils.dataReader.PropertyReader;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomeTest extends BaseTest {


    @Test(groups = {"positive"})

    public void filterProductsFromLtoHPrices() {

        HomePage homePage = new HomePage(driver);
        homePage.filterProductsByPrice("lohi").
                verifyFilterAppliedSuccessfully("lohi");

    }


    @Test(groups = {"positive"})

    public void filterProductsFromHtoLPrices() {

        HomePage homePage = new HomePage(driver);
        homePage.filterProductsByPrice("hilo").
                verifyFilterAppliedSuccessfully("hilo");

    }

    @Test(groups = {"positive"})
    public void filterProductsFromAtoZ() {
        HomePage homePage = new HomePage(driver);
        homePage.filterProductsAlphabetically("az").verifyFilterAlphabeticallySuccessfully("az");
    }

    @Test(groups = {"positive"})

    public void filterProductsFromZtoA() {
        HomePage homePage = new HomePage(driver);
        homePage.filterProductsAlphabetically("za").verifyFilterAlphabeticallySuccessfully("za");
    }

    @Test(groups = {"positive"})
    public void addTwoItemsInCart() {
        HomePage homePage = new HomePage(driver);
        homePage.addProductsToCart().verifyCartBadgeCount(2);

        homePage.verifyProductsInCart();
        homePage.assertAll();

    }

    @Test(groups = {"positive"})
    public void resetAppTC() {
        HomePage homePage = new HomePage(driver);
        homePage.addProductsToCart().
                resetAppState().
                verifyItemsRemovedFromCart().
                verifyButtonState().
                assertAll();

    }

    @Test(groups = {"positive"})
    public void logoutTC() {
        HomePage homePage = new HomePage(driver);
        homePage.handleChromePopup();
        homePage.
                logout().
                verifyLoggedOutSuccessfully(PropertyReader.getProperty("baseURL"));
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        driver = new GUIDriver();
        new BrowserActions(driver.get()).navigateTo(PropertyReader.getProperty("baseURL"));


        LoginPage loginPage = new LoginPage(driver);

        loginPage.
                enterUsername(testData.getJsonData("validUsername")).
                enterPassword(testData.getJsonData("validPassword")).
                clickLoginButton();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quitDriver();
    }


}
