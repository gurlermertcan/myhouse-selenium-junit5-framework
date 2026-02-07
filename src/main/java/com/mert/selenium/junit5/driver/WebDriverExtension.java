package com.mert.selenium.junit5.driver;

import org.junit.jupiter.api.extension.BeforeEachCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.openqa.selenium.WebDriver;

import com.mert.selenium.junit5.base.BaseTest;

public class WebDriverExtension implements BeforeEachCallback {

    @Override
    public void beforeEach(ExtensionContext context) {
        Object testInstance = context.getRequiredTestInstance();
        BaseTest baseTest = (BaseTest) testInstance;
        WebDriver driver = baseTest.getWebDriver();
        WebDriverStore.putWebDriver(context, driver);
    }
}
