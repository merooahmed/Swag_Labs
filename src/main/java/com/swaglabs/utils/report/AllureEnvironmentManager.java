package com.swaglabs.utils.report;

import com.google.common.collect.ImmutableMap;
import com.swaglabs.utils.logs.LogsManger;
import com.swaglabs.utils.report.AllureBinaryManager;
import com.swaglabs.utils.report.AllureConstants;

import java.io.File;

import static com.github.automatedowl.tools.AllureEnvironmentWriter.allureEnvironmentWriter;
import static com.swaglabs.utils.dataReader.PropertyReader.getProperty;

public class AllureEnvironmentManager {
    public static void setEnvironmentVariables() {
        allureEnvironmentWriter(
                ImmutableMap.<String, String>builder()
                        .put("OS", getProperty("os.name"))
                        .put("Java version:", getProperty("java.runtime.version"))
                        .put("Browser", getProperty("browserType"))
                        .put("Execution Type", getProperty("executionType"))
                        .put("URL", getProperty("baseURL"))
                        .build(),  String.valueOf(AllureConstants.RESULTS_FOLDER) + File.separator
        );
        LogsManger.info("Allure environment variables set.");
        AllureBinaryManager.downloadAndExtract();
    }
}