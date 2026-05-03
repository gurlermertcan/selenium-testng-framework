package com.test.selenium.testng.listener;

import org.testng.IClassListener;
import org.testng.ITestClass;

import com.test.selenium.testng.utils.Log;

public class TestSuiteListener implements IClassListener {

    @Override
    public void onBeforeClass(ITestClass testClass) {
        Log.info("==============================================");
        Log.info("TEST CLASS STARTED: " + testClass.getRealClass().getSimpleName());
        Log.info("==============================================");
    }

    @Override
    public void onAfterClass(ITestClass testClass) {
        Log.info("==============================================");
        Log.info("TEST CLASS FINISHED: " + testClass.getRealClass().getSimpleName());
        Log.info("==============================================");
    }
}
