package com.mert.selenium.junit5.listener;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestExecutionExceptionHandler;

import com.mert.selenium.junit5.utils.Screenshots;

public class TestExceptionListener implements TestExecutionExceptionHandler {

    @Override
    public void handleTestExecutionException(ExtensionContext context, Throwable throwable) throws Throwable {
        Screenshots.Screenshot(context, throwable);
    }
}