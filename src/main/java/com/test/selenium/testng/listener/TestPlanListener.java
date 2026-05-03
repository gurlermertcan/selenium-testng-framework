package com.test.selenium.testng.listener;

import com.test.selenium.testng.utils.Log;
import org.testng.IExecutionListener;

public class TestPlanListener implements IExecutionListener {

    private static long startTimeMillis;

    @Override
    public void onExecutionStart() {
        startTimeMillis = System.currentTimeMillis();
        Log.info("TEST EXECUTION STARTED");
    }

    @Override
    public void onExecutionFinish() {
        long elapsed = System.currentTimeMillis() - startTimeMillis;
        Log.info("TEST EXECUTION FINISHED in " + elapsed + " ms");
    }
}
