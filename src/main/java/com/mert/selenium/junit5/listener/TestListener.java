package com.mert.selenium.junit5.listener;

import java.util.Optional;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;

import com.mert.selenium.junit5.config.Config;
import com.mert.selenium.junit5.utils.Log;

public class TestListener implements TestWatcher {
        
    @Override
    public void testSuccessful(ExtensionContext context) {
        String testName = context.getDisplayName();
        Log.info(testName + " PASSED");
        if (Config.IS_RPR) {
            //Rapor
        } else {
            Log.info("Rapor gerekli yapılandırmalara uymadığı için gönderilmedi.");
        }
    }
    
    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        String testName = context.getDisplayName();
        String testFailCause = cause.getMessage();
        Log.error(testName + " FAILED with cause : " + testFailCause);
        if (Config.IS_RPR) {
        	//Rapor
        } else {
            Log.info("Rapor gerekli yapılandırmalara uymadığı için gönderilmedi.");
        }
    }
    
    @Override
    public void testDisabled(ExtensionContext context, Optional<String> reason) {

    }
    
    @Override
    public void testAborted(ExtensionContext context, Throwable cause) {

    }
}