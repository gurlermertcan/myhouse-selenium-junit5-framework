package com.mert.selenium.junit5.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class OurCompanySecurePaymentPage extends BasePage{
	
	private HomepagePage homepagePage;
	
	public OurCompanySecurePaymentPage(WebDriver webDriver) {
		super(webDriver);
		PageFactory.initElements(webDriver, this);
		homepagePage = new HomepagePage(webDriver);
	}

	public Boolean ourCompanySecurePaymentPagePopUpNotWait(){
		homepagePage.createCookie();
		homepagePage.ourCompanySecurePaymentButtonWaitClick();
		waitForBrowserToPause(5);
		return executeAndReturnStatus(() -> homepagePage.popUpCloseButtonWait());
	}
}
