package com.mert.selenium.junit5.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class ContantUsPage extends BasePage{

	private HomepagePage homepagePage;
	
	public ContantUsPage(WebDriver webDriver) {
		super(webDriver);
		PageFactory.initElements(webDriver, this);
		homepagePage = new HomepagePage(webDriver);
	}
	
	public Boolean contantUsPagePopUpNotWait(){
		homepagePage.createCookie();
		homepagePage.contantUsButtonWaitClick();
		waitForBrowserToPause(5);
		return executeAndReturnStatus(() -> homepagePage.popUpCloseButtonWait());
	}
}
