package com.mert.selenium.junit5.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class OurCompanyContactUsPage extends BasePage{
	
	private HomepagePage homepagePage;
	
	public OurCompanyContactUsPage(WebDriver webDriver) {
		super(webDriver);
		PageFactory.initElements(webDriver, this);
		homepagePage = new HomepagePage(webDriver);
	}

	public Boolean ourCompanyContactUsPagePopUpNotWait(){
		homepagePage.createCookie();
		homepagePage.ourCompanyContactUsButtonWaitClick();
		waitForBrowserToPause(5);
		return executeAndReturnStatus(() -> homepagePage.popUpCloseButtonWait());
	}
}
