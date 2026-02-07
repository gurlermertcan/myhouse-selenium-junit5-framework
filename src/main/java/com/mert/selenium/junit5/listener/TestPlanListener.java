package com.mert.selenium.junit5.listener;

import org.junit.platform.launcher.TestExecutionListener;
import org.junit.platform.launcher.TestPlan;

public class TestPlanListener implements TestExecutionListener {

    private static TestPlan testPlan;

    @Override
    public void testPlanExecutionStarted(TestPlan plan) {
        
    }

    public static TestPlan getTestPlan() {
        return testPlan;
    }
}
