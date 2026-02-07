package com.mert.selenium.junit5.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class ClothesMenPage extends BasePage{

	private HomepagePage homepagePage;

	public ClothesMenPage(WebDriver webDriver) {
		super(webDriver);
		PageFactory.initElements(webDriver, this);
		homepagePage = new HomepagePage(webDriver);
	}
	
	public Boolean clothesMenPagePopUpNotWait(){
		homepagePage.createCookie();
		homepagePage.clothesButtonWaitMoveToElement();
		homepagePage.clothesMenButtonWaitClick();
		waitForBrowserToPause(5);
		return executeAndReturnStatus(() -> homepagePage.popUpCloseButtonWait());
	}

}
