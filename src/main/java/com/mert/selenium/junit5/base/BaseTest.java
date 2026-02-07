package com.mert.selenium.junit5.base;

import java.time.Duration;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.mert.selenium.junit5.listener.TestAfterListener;
import com.mert.selenium.junit5.listener.TestExceptionListener;
import com.mert.selenium.junit5.listener.TestListener;
import com.mert.selenium.junit5.listener.TestSuiteListener;
import com.mert.selenium.junit5.utils.Log;
import com.mert.selenium.junit5.config.SeleniumConfig;
import com.mert.selenium.junit5.driver.WebDriverExtension;
import com.mert.selenium.junit5.driver.WebDriverFactory;
import com.mert.selenium.junit5.utils.BrowserUtil;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.MethodName.class)
@ExtendWith({
WebDriverExtension.class,
TestListener.class,
TestSuiteListener.class,
TestExceptionListener.class,
TestAfterListener.class
})

public class BaseTest {

	private WebDriver webDriver;

	@BeforeAll
	public void setUpAll() {
		WebDriverFactory factory = new WebDriverFactory();
		webDriver = factory.createDriver(null);
	    if (SeleniumConfig.isHeadless()) {
	        webDriver.manage().window().setSize(new org.openqa.selenium.Dimension(SeleniumConfig.HEADLESS_WIDTH,SeleniumConfig.HEADLESS_HEIGHT));
	    } 
	    else {
	        webDriver.manage().window().maximize();
	    }
		webDriver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
		webDriver.manage().timeouts().scriptTimeout(Duration.ofSeconds(SeleniumConfig.SCRIPT_WAIT));
		
	}

	@BeforeEach
	public void beforeEachTest() {
		Log.info("TEST STARTED..");
		webDriver.get(SeleniumConfig.BASE_URL);
	}

	@AfterEach
	public void afterEachTest() {
        WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(1));
        wait.until(d -> true);
		Log.info("TEST FINISH...");
		BrowserUtil.closeAllTabsExceptMain(webDriver);
	}

	@AfterAll
	public void tearDownAll() {
		if (webDriver != null) {
			webDriver.quit();
			webDriver = null;
		}
	}

	public WebDriver getWebDriver() {
		return webDriver;
	}
}

