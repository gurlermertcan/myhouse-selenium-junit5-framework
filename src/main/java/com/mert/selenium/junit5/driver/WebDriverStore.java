package com.mert.selenium.junit5.driver;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.openqa.selenium.WebDriver;

public final class WebDriverStore {

    private static final ExtensionContext.Namespace NAMESPACE =
            ExtensionContext.Namespace.create(WebDriverStore.class);

    private static final String KEY = "WEB_DRIVER";

    public static void putWebDriver(ExtensionContext context, WebDriver driver) {
        context.getStore(NAMESPACE).put(KEY, driver);
    }

    public static WebDriver getWebDriver(ExtensionContext context) {
        return context.getStore(NAMESPACE).get(KEY, WebDriver.class);
    }

    public static void removeWebDriver(ExtensionContext context) {
        context.getStore(NAMESPACE).remove(KEY);
    }
}
