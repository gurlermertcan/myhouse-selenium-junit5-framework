package com.mert.selenium.junit5.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class OurCompanyDeliveryPage extends BasePage{
	
	private HomepagePage homepagePage;
	
	public OurCompanyDeliveryPage(WebDriver webDriver) {
		super(webDriver);
		PageFactory.initElements(webDriver, this);
		homepagePage = new HomepagePage(webDriver);
	}

	public Boolean ourCompanyDeliveryPagePopUpNotWait(){
		homepagePage.createCookie();
		homepagePage.ourCompanyDeliveryButtonWaitClick();
		waitForBrowserToPause(5);
		return executeAndReturnStatus(() -> homepagePage.popUpCloseButtonWait());
	}
}
