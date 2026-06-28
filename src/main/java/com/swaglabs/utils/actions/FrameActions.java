package com.swaglabs.utils.actions;

import com.swaglabs.utils.WaitManger;
import com.swaglabs.utils.logs.LogsManger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.logging.Logs;

public class FrameActions {
    private final WebDriver driver;
    private final WaitManger waitManger;

    public FrameActions(WebDriver driver) {
        this.driver = driver;
        this.waitManger = new WaitManger(driver);

    }

    public void switchToFrameByIndex(int index) {
        waitManger.fluentWait().until(d -> {
            try {
                d.switchTo().frame(index);
                LogsManger.info("switched to "+ index);
                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }
    public void switchToFrameByNameorId(String nameorId) {
        waitManger.fluentWait().until( d -> {
            try {
                d.switchTo().frame(nameorId);
                LogsManger.info("switched to element by name or id "+ nameorId);

                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }
    public void switchToFrameByElement(By frameLocator) {
        waitManger.fluentWait().until( d -> {
            try {
                d.switchTo().frame(d.findElement(frameLocator));
                LogsManger.info("switched to frame by element "+ frameLocator);

                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }
    public void switchToDefaultContent() {
        waitManger.fluentWait().until( d -> {
            try {
                d.switchTo().defaultContent();
                LogsManger.info("default content");
                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }
}

