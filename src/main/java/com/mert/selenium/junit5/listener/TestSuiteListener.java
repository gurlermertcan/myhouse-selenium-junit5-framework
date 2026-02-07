package com.mert.selenium.junit5.listener;

import org.junit.jupiter.api.extension.AfterAllCallback;
import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.ExtensionContext;

import com.mert.selenium.junit5.utils.Log;

public class TestSuiteListener implements BeforeAllCallback, AfterAllCallback {

    @Override
    public void beforeAll(ExtensionContext context) {
        Log.info("╔══════════════════════════════════════════════╗");
        Log.info("║        TEST CLASS BAŞLADI                    ║");
        Log.info("╚══════════════════════════════════════════════╝");
    }

    @Override
    public void afterAll(ExtensionContext context) {
        Log.info("╔══════════════════════════════════════════════╗");
        Log.info("║        TEST CLASS TAMAMLANDI                 ║");
        Log.info("╚══════════════════════════════════════════════╝");
    }

}