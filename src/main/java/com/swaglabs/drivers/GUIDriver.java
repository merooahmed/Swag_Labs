package com.swaglabs.drivers;

import com.swaglabs.utils.actions.AlertActions;
import com.swaglabs.utils.actions.BrowserActions;
import com.swaglabs.utils.actions.ElementActions;
import com.swaglabs.utils.actions.FrameActions;
import com.swaglabs.utils.dataReader.PropertyReader;
import com.swaglabs.utils.logs.LogsManger;
import com.swaglabs.validations.Validation;
import com.swaglabs.validations.Verification;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ThreadGuard;

public class GUIDriver {
    //System.out.println("browser type is :"+browser);
    private ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    public GUIDriver() {
        System.out.println("=== DEBUG: GUIDriver constructor called");
        System.out.println("=== DEBUG: browserType = " + PropertyReader.getProperty("browserType"));
        System.out.println("=== DEBUG: System.getProperty = " + System.getProperty("browserType"));

        final String browser = PropertyReader.getProperty("browserType");

        Browser browserType = Browser.valueOf(browser.toUpperCase());

        LogsManger.info("starting driver for browser :" + browserType);
        AbstractDriver abstractDriver = browserType.getDriverFactory();

        WebDriver driver = ThreadGuard.protect(abstractDriver.createDriver());
        driverThreadLocal.set(driver);
    }

    public ElementActions element() {
        return new ElementActions(get());
    }

    public BrowserActions browser() {
        return new BrowserActions(get());
    }

    public FrameActions frame() {
        return new FrameActions(get());
    }

    public AlertActions alert() {
        return new AlertActions(get());
    }

    public Validation validation() {
        return new Validation(get());
    }

    public Verification verification() {
        return new Verification(get());
    }


    public WebDriver get() {


        return driverThreadLocal.get();
    }

    public void quitDriver() {
        driverThreadLocal.get().quit();
    }


}
