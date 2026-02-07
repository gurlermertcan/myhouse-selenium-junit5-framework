package com.mert.selenium.junit5.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class YourAccountPersonalInfoPage extends BasePage{
	
	private HomepagePage homepagePage;
	
	public YourAccountPersonalInfoPage(WebDriver webDriver) {
		super(webDriver);
		PageFactory.initElements(webDriver, this);
		homepagePage = new HomepagePage(webDriver);
	}

	public Boolean yourAccountPersonalInfoPagePopUpNotWait(){
		homepagePage.createCookie();
		homepagePage.yourAccountPersonalInfoButtonWaitClick();
		waitForBrowserToPause(5);
		return executeAndReturnStatus(() -> homepagePage.popUpCloseButtonWait());
	}
}
