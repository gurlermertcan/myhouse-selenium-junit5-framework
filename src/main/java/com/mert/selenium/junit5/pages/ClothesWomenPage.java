package com.mert.selenium.junit5.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class ClothesWomenPage extends BasePage{

	private HomepagePage homepagePage;

	public ClothesWomenPage(WebDriver webDriver) {
		super(webDriver);
		PageFactory.initElements(webDriver, this);
		homepagePage = new HomepagePage(webDriver);
	}
	
	public Boolean clothesWomenPopUpNotWait(){
		homepagePage.createCookie();
		homepagePage.clothesButtonWaitMoveToElement();
		homepagePage.clothesWomenButtonWaitClick();
		waitForBrowserToPause(5);
		return executeAndReturnStatus(() -> homepagePage.popUpCloseButtonWait());
	}

}
