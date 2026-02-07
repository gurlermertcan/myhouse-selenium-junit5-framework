package com.mert.selenium.junit5.utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.mert.selenium.junit5.config.Config;
import com.mert.selenium.junit5.driver.WebDriverStore;

public class Screenshots {

	public static void Screenshot(ExtensionContext context, Throwable throwable) throws Throwable {
        Log.error("✗ HATA: " + context.getDisplayName());
        Log.error("  Mesaj: " + throwable.getMessage());
        if (!Config.IS_UI) {
            throw throwable;
        }
        try {
            WebDriver driver = WebDriverStore.getWebDriver(context);
            if (driver != null) {
                String testName = context.getDisplayName().replaceAll("\\W+", "_");
                takeScreenshot(driver, testName + "Error");
                Log.info("Hata anı ekran görüntüsü kaydedildi: " + testName);
            } else {
                Log.error("WebDriver bulunamadı. Screenshot alınamadı.");
            }
        } catch (Exception e) {
            Log.error("Screenshot alınırken teknik bir hata oluştu: " + e.getMessage());
        }
        throw throwable;
    }
	
	private static void takeScreenshot(WebDriver webDriver, String baseFileName) {
		String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
		String fileName = String.format("%s_%s.png", baseFileName, timestamp);
		File srcFile = ((TakesScreenshot) webDriver).getScreenshotAs(OutputType.FILE);
		try {
			File destFile = new File("screenshots/" + fileName);
			destFile.getParentFile().mkdirs();
			Files.copy(srcFile.toPath(), destFile.toPath());
			Log.info("Ekran görüntüsü kaydedildi:" + destFile.getAbsolutePath());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
