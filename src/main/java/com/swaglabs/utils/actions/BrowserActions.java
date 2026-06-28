package com.swaglabs.utils.actions;

import com.swaglabs.utils.logs.LogsManger;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;

public class BrowserActions {
    private final WebDriver driver;
    public BrowserActions(WebDriver driver){
        this.driver=driver;
    }
    public void maximizeWindow() {
        driver.manage().window().maximize();
    }
    // get current web page's URL
    public String getCurrentUrl() {
        String url = driver.getCurrentUrl();
        LogsManger.info("Current URL: "+url);
        return url;
    }
    // Navigate to a specific URL
        @Step("Navigate to URL: {url}")
    public void navigateTo(String url) {
        driver.get(url);
        LogsManger.info("Navigated to : URL"+url);

    }

    // Refresh the current page
    public void refreshPage() {
        driver.navigate().refresh();
    }
    // close the current window
    public void closeCurrentWindow() {
        driver.close();
    }
    public  void  openNewWindow(){
        driver.switchTo().newWindow(WindowType.WINDOW);
    }
    public String getErrorMSg(By locator){

        return driver.findElement(locator).getText();
    }
}
