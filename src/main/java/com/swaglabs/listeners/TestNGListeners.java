package com.swaglabs.listeners;

import com.swaglabs.FileUtils;
import com.swaglabs.drivers.WebDriverProvider;
import com.swaglabs.media.ScreenRecordManger;
import com.swaglabs.media.ScreenshotsManger;
import com.swaglabs.utils.logs.LogsManger;
import com.swaglabs.utils.report.AllureAttachmentManager;
import com.swaglabs.utils.report.AllureConstants;
import com.swaglabs.utils.report.AllureEnvironmentManager;
import com.swaglabs.utils.report.AllureReportGenerator;
import com.swaglabs.validations.Validation;
import org.openqa.selenium.WebDriver;
import org.testng.IExecutionListener;
import org.testng.IInvokedMethodListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;

import static com.swaglabs.utils.dataReader.PropertyReader.loadProperties;

public class TestNGListeners implements IExecutionListener, IInvokedMethodListener, ITestListener {
    @Override
    public void onExecutionStart() {
        LogsManger.info("Test Execution started");


        cleanTestOutputDirectories();
        LogsManger.info("Directories cleaned");

        createTestOutputDirectories();
        LogsManger.info("Directories created");

        loadProperties();
        LogsManger.info("Properties loaded");


        AllureEnvironmentManager.setEnvironmentVariables();
        LogsManger.info("Allure environment set");
    }

    @Override
    public void onExecutionFinish() {
        AllureReportGenerator.generateReports(false);
        AllureReportGenerator.copyHistory();
        LogsManger.info("History copied");
        AllureReportGenerator.generateReports(true);
        String newFileName = AllureReportGenerator.renameReport();
        AllureReportGenerator.openReport(newFileName);
        LogsManger.info("Test Execution Finished");

    }

    @Override
    public void beforeInvocation(org.testng.IInvokedMethod method, org.testng.ITestResult testResult) {
        if (method.isTestMethod()) {
            ScreenRecordManger.startRecording();
            LogsManger.info("Test Case " + testResult.getName() + " started");
        }
    }

    @Override
    public void afterInvocation(org.testng.IInvokedMethod method, org.testng.ITestResult testResult) {
        WebDriver driver = null;
        if (method.isTestMethod()) {
            ScreenRecordManger.stopRecording(testResult.getName());
            Validation.assertAll();
            if (testResult.getInstance() instanceof WebDriverProvider provider)
                driver = provider.getWebDriver();
            switch (testResult.getStatus()) {
                case ITestResult.FAILURE -> {
                    try {
                        ScreenshotsManger.takeFullPageScreenshot(driver, "failed-" + testResult.getName());
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }

                case ITestResult.SUCCESS -> {
                    try {
                        ScreenshotsManger.takeFullPageScreenshot(driver, "passed-" + testResult.getName());
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }

                case ITestResult.SKIP -> {
                    try {
                        ScreenshotsManger.takeFullPageScreenshot(driver, "skipped-" + testResult.getName());
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }

            }
            AllureAttachmentManager.attachLogs();
            AllureAttachmentManager.attachRecords(testResult.getName());
        } else if (method.isConfigurationMethod()) {
            // For Configuration Methods: Log Only
            switch (testResult.getStatus()) {
                case ITestResult.FAILURE -> LogsManger.info("Configuration Method ", testResult.getName(), "failed");
                case ITestResult.SUCCESS -> LogsManger.info("Configuration Method ", testResult.getName(), "passed");
                case ITestResult.SKIP -> LogsManger.info("Configuration Method ", testResult.getName(), "skipped");
            }
        }
    }




    @Override
    public void onTestSuccess(org.testng.ITestResult result) {
        LogsManger.info("Test case", result.getName(), "passed");

    }

    @Override
    public void onTestFailure(org.testng.ITestResult result) {
        LogsManger.info("Test case", result.getName(), "failed");
    }

    @Override
    public void onTestSkipped(org.testng.ITestResult result) {
        LogsManger.info("Test case", result.getName(), "skipped");

    }



    private void cleanTestOutputDirectories() {
        FileUtils.cleanDirectory(AllureConstants.RESULTS_FOLDER.toFile());
        FileUtils.cleanDirectory(new File(ScreenshotsManger.SCREENSHOTS_PATH));
        FileUtils.cleanDirectory(new File(ScreenRecordManger.RECORDING_PATH));
        FileUtils.forceDelete(new File(LogsManger.LOGS_PATH+File.separator+"execution.log"));
    }

    private void createTestOutputDirectories() {
        FileUtils.createDirectory(ScreenshotsManger.SCREENSHOTS_PATH);
        FileUtils.createDirectory(ScreenRecordManger.RECORDING_PATH);
    }
}
