package com.swaglabs.media;

import com.swaglabs.utils.TimeManger;
import com.swaglabs.utils.logs.LogsManger;
import com.swaglabs.utils.report.AllureAttachmentManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;

public class ScreenshotsManger {
    public static final String SCREENSHOTS_PATH ="test-output/screenshots/" ;

    //take full page screenshot
    public static void takeFullPageScreenshot(WebDriver driver, String screenshotName) throws IOException {
        try {
            File screenshot = ((TakesScreenshot) driver ).getScreenshotAs(OutputType.FILE);
            //save the screenshot to a file
            File screenshotFile= new File(SCREENSHOTS_PATH+ screenshotName + "-"+ TimeManger.getTimestamp()+".png");
            FileUtils.copyFile(screenshot,screenshotFile);

            AllureAttachmentManager.attachScreenshot(screenshotName,screenshotFile.getAbsolutePath());
            LogsManger.info("capturing screenshot succeeded");

        } catch (Exception e) {
            LogsManger.error("capturing screenshot failed: "+e.getMessage());
        }

    }
    // Take screenshot of a specific element
    public static void takeElementScreenshot(WebDriver driver, By elementSelector) {
        try {
            // Highlight the element if needed (not implemented here)
            // Capture screenshot using TakesScreenshot
            String ariaName = driver.findElement(elementSelector).getAccessibleName();
            File screenshotSrc = driver.findElement(elementSelector).getScreenshotAs(OutputType.FILE);

            // Save screenshot to a file if needed
            File screenshotFile = new File(SCREENSHOTS_PATH + ariaName + "-" + TimeManger.getTimestamp() + ".png");
            FileUtils.copyFile(screenshotSrc, screenshotFile);
LogsManger.info("capturing element screenshot succeeded");
        } catch (Exception e) {
            LogsManger.error("Failed to Capture Element Screenshot" , e.getMessage());
        }
    }



}
