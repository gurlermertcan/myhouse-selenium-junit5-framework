package com.mert.selenium.junit5.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class OurCompanyTermsAndConditionsOfUsePage extends BasePage{
	
	private HomepagePage homepagePage;
	
	public OurCompanyTermsAndConditionsOfUsePage(WebDriver webDriver) {
		super(webDriver);
		PageFactory.initElements(webDriver, this);
		homepagePage = new HomepagePage(webDriver);
	}

	public Boolean ourCompanyTermsAndConditionsOfUsePagePopUpNotWait(){
		homepagePage.createCookie();
		homepagePage.ourCompanyTermsAndConditionsOfUseButtonWaitClick();
		waitForBrowserToPause(5);
		return executeAndReturnStatus(() -> homepagePage.popUpCloseButtonWait());
	}
}
