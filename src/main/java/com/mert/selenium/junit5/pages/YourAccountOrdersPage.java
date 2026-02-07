package com.mert.selenium.junit5.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class YourAccountOrdersPage extends BasePage{
	
	private HomepagePage homepagePage;
	
	public YourAccountOrdersPage(WebDriver webDriver) {
		super(webDriver);
		PageFactory.initElements(webDriver, this);
		homepagePage = new HomepagePage(webDriver);
	}

	public Boolean yourAccountOrdersPagePopUpNotWait(){
		homepagePage.createCookie();
		homepagePage.yourAccountOrdersButtonWaitClick();
		waitForBrowserToPause(5);
		return executeAndReturnStatus(() -> homepagePage.popUpCloseButtonWait());
	}
}
