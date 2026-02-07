package com.mert.selenium.junit5.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class YourAccountAddressesPage extends BasePage{
	
	private HomepagePage homepagePage;
	
	public YourAccountAddressesPage(WebDriver webDriver) {
		super(webDriver);
		PageFactory.initElements(webDriver, this);
		homepagePage = new HomepagePage(webDriver);
	}

	public Boolean yourAccountAddressesPagePopUpNotWait(){
		homepagePage.createCookie();
		homepagePage.yourAccountAddressesButtonWaitClick();
		waitForBrowserToPause(5);
		return executeAndReturnStatus(() -> homepagePage.popUpCloseButtonWait());
	}
}
