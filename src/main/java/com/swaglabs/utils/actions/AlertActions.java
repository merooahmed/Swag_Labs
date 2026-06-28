package com.swaglabs.utils.actions;

import com.swaglabs.utils.WaitManger;
import com.swaglabs.utils.logs.LogsManger;
import org.openqa.selenium.WebDriver;

public class AlertActions {
    private final WebDriver driver;
    private final WaitManger waitManger;

    public AlertActions(WebDriver driver) {
        this.driver = driver;
        this.waitManger = new WaitManger(driver);

    }


    public void acceptAlert() {
        waitManger.fluentWait().until(d ->
        {
            try {
                d.switchTo().alert().accept();
                return true;
            } catch (Exception e) {
                LogsManger.error("Failed to accept alert :",e.getMessage());
                return false;
            }
        });
    }

    /**
     * Dismisses the alert
     */
    public void dismissAlert() {
        waitManger.fluentWait().until(d ->
        {
            try {
                d.switchTo().alert().dismiss();
                return true;
            } catch (Exception e) {
                LogsManger.error("Failed to dismiss alert :",e.getMessage());

                return false;
            }
        });
    }

    public String getAlertText() {
      return   waitManger.fluentWait().until(d ->
        {
            try {
                String text = d.switchTo().alert().getText();
                return !text.isEmpty() ? text : null;
            } catch (Exception e) {
                LogsManger.error("Failed to get alert text :",e.getMessage());

                return null;
            }
        });
    }
    public void sendAlertText(String text) {
        waitManger.fluentWait().until(d ->
        {
            try {
                d.switchTo().alert().sendKeys(text);
                return true;
            } catch (Exception e) {
                LogsManger.error("Failed to sent text to alert :",e.getMessage());

                return false;
            }
        });
    }

}