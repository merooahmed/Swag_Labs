package com.swaglabs.utils.actions;

import com.swaglabs.utils.WaitManger;
import com.swaglabs.utils.logs.LogsManger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.io.File;
import java.util.List;

public class ElementActions {
    private final WebDriver driver;
    private final WaitManger waitManger;

    public ElementActions(WebDriver driver) {
        this.driver = driver;
        this.waitManger = new WaitManger(driver);
    }

    public void click(By locator) {
        waitManger.fluentWait().until(d -> {
                    try {
                        WebElement element = d.findElement(locator);
                        scrollToElemnetJS(locator);
                        element.click();
                        LogsManger.info("clicked on element : " + locator);
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                }

        );
    }


    public void select(By locator, String filterType) {
        waitManger.fluentWait().until(d -> {
                    try {
                        WebElement element = d.findElement(locator);

                        new Select(element).selectByValue(filterType);
                        LogsManger.info("selected value: " + filterType + " from element: " + locator);
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                }

        );
    }


    public void type(By locator, String text) {
        waitManger.fluentWait().until(d -> {
                    try {
                        WebElement element = d.findElement(locator);
                        scrollToElemnetJS(locator);
                        element.clear();
                        element.sendKeys(text);
                        LogsManger.info("Typed text" + text + "into element : " + locator);
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                }

        );
    }

   /* public void getText(By locator) {


        waitManger.fluentWait().until(d -> {
                    try {
                        WebElement element = d.findElement(locator);
                        scrollToElemnetJS(locator);
                        String msg = element.getText();
                        LogsManger.info("Retrieved text from element: " + locator + "text:" + msg);
                        return !msg.isEmpty() ? msg : null;

                    } catch (Exception e) {
                        return false;
                    }
                }

        );
    }
*/


    public String getText(By locator) {

        String retrievedText = waitManger.fluentWait().until(d -> {
            try {
                WebElement element = d.findElement(locator);
                scrollToElemnetJS(locator);
                String msg = element.getText();
                LogsManger.info("Retrieved text from element: " + locator + " text: " + msg);

                return !msg.isEmpty() ? msg : null;
            } catch (Exception e) {
                return null;
            }
        });

        return retrievedText;
    }

    public WebElement findElement(By locator) {
        return driver.findElement(locator);
    }


    public List<WebElement> findElements(By locator) {
        return driver.findElements(locator);
    }


    public void scrollToElemnetJS(By locator) {
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("""
                arguments[0].scrollIntoView({behaviour:"auto",block:"centre",inline:"centre"});""", findElement(locator));

    }


    //upload file
    public void uploadFile(By locator, String filePath) {
        String fileAbsolute = System.getProperty("user.dir") + File.separator + filePath;

        waitManger.fluentWait().until((WebDriver d) ->
        {
            try {
                WebElement element = d.findElement(locator);
                scrollToElemnetJS(locator);
                element.sendKeys(fileAbsolute);
                LogsManger.info("upload file: " + fileAbsolute + "to element" + locator);
                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }

    public void waitForPageTitle(String text) {
        waitManger.fluentWait().until(d -> {
            try {
                String pageText = d.findElement(By.className("title")).getText();

                return pageText.contains(text);
            } catch (Exception e) {
                return false;
            }
        });

        LogsManger.info("Page successfully contains the text: " + text);
    }


}
