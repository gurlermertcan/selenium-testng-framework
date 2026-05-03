package com.test.selenium.testng.listener;

import com.test.selenium.testng.config.Config;
import com.test.selenium.testng.utils.Log;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        Log.info(testName + " PASSED");
        if (Config.IS_RPR) {
            // Report
        } else {
            Log.info("Rapor gerekli yapilandirmalara uymadigi icin gonderilmedi.");
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        Throwable cause = result.getThrowable();
        String failCause = cause != null ? cause.getMessage() : "Unknown error";
        Log.error(testName + " FAILED with cause : " + failCause);
        if (Config.IS_RPR) {
            // Report
        } else {
            Log.info("Rapor gerekli yapilandirmalara uymadigi icin gonderilmedi.");
        }
    }
}
