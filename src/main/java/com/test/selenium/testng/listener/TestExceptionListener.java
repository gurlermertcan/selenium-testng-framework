package com.test.selenium.testng.listener;

import com.test.selenium.testng.utils.Screenshots;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestExceptionListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        Screenshots.capture(result);
    }
}
