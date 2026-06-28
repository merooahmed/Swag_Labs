/*package com.swaglabs.tests;

import com.swaglabs.pages.components.LoginPage;
import com.swaglabs.utils.actions.BrowserActions;
import com.swaglabs.utils.dataReader.PropertyReader;
import org.testng.annotations.BeforeClass;

public class BaseAuthTest extends BaseTest {

    protected LoginPage loginPage;

    @BeforeClass
    public void beforeHomeClass() {

        loginPage = new LoginPage(driver);
        new BrowserActions(driver.get()).navigateTo("https://www.saucedemo.com/");

        loginPage
                .enterUsername(PropertyReader.getProperty("validUsername"))
                .enterPassword(PropertyReader.getProperty("validPassword"))
                .clickLoginButton();
    }

}
*/