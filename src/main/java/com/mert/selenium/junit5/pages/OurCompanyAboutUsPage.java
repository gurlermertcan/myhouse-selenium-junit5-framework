package com.mert.selenium.junit5.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class OurCompanyAboutUsPage extends BasePage{
	
	private HomepagePage homepagePage;
	
	public OurCompanyAboutUsPage(WebDriver webDriver) {
		super(webDriver);
		PageFactory.initElements(webDriver, this);
		homepagePage = new HomepagePage(webDriver);
	}

	public Boolean ourCompanyAboutUsPagePopUpNotWait(){
		homepagePage.createCookie();
		homepagePage.ourCompanyAboutUsButtonWaitClick();
		waitForBrowserToPause(5);
		return executeAndReturnStatus(() -> homepagePage.popUpCloseButtonWait());
	}
}
