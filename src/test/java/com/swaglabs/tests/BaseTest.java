package com.swaglabs.tests;

import com.swaglabs.drivers.GUIDriver;
import com.swaglabs.drivers.WebDriverProvider;
import com.swaglabs.utils.dataReader.JsonReader;
import com.swaglabs.utils.logs.LogsManger;
import org.apache.logging.log4j.core.util.JsonUtils;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

public class BaseTest implements WebDriverProvider {
    protected GUIDriver driver;
    protected JsonReader testData;
    protected JsonReader checkoutData;

  /*  @BeforeSuite
    public void beforeSuite() {
        driver = new GUIDriver();
    }*/


    @BeforeClass(alwaysRun = true)
    public void beforeClass() {
        LogsManger.info("json data collecting started");
        testData = new JsonReader("login-data");
        checkoutData = new JsonReader("checkout-data");
    }


    @Override
    public WebDriver getWebDriver() {
        return driver.get();
    }

}
