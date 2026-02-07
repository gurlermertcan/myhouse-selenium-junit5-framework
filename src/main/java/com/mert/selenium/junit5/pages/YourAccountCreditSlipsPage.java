package com.mert.selenium.junit5.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class YourAccountCreditSlipsPage extends BasePage{
	
	private HomepagePage homepagePage;
	
	public YourAccountCreditSlipsPage(WebDriver webDriver) {
		super(webDriver);
		PageFactory.initElements(webDriver, this);
		homepagePage = new HomepagePage(webDriver);
	}

	public Boolean yourAccountCreditSlipsPagePopUpNotWait(){
		homepagePage.createCookie();
		homepagePage.yourAccountCreditSlipsButtonWaitClick();
		waitForBrowserToPause(5);
		return executeAndReturnStatus(() -> homepagePage.popUpCloseButtonWait());
	}
}
