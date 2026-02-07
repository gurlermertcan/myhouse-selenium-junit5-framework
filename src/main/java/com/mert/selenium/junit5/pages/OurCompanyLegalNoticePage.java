package com.mert.selenium.junit5.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class OurCompanyLegalNoticePage extends BasePage{
	
	private HomepagePage homepagePage;
	
	public OurCompanyLegalNoticePage(WebDriver webDriver) {
		super(webDriver);
		PageFactory.initElements(webDriver, this);
		homepagePage = new HomepagePage(webDriver);
	}

	public Boolean ourCompanyLegalNoticePagePopUpNotWait(){
		homepagePage.createCookie();
		homepagePage.ourCompanyLegalNoticeButtonWaitClick();
		waitForBrowserToPause(5);
		return executeAndReturnStatus(() -> homepagePage.popUpCloseButtonWait());
	}
}
