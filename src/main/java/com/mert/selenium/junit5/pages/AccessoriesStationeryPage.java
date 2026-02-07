package com.mert.selenium.junit5.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class AccessoriesStationeryPage extends BasePage{

	private HomepagePage homepagePage;
	
	public AccessoriesStationeryPage(WebDriver webDriver) {
		super(webDriver);
		PageFactory.initElements(webDriver, this);
		homepagePage = new HomepagePage(webDriver);
	}

	public Boolean accessoriesStationeryPagePopUpNotWait(){
		homepagePage.createCookie();
		homepagePage.accessoriesButtonWaitMoveToElement();
		homepagePage.accessoriesStationeryButtonWaitClick();
		waitForBrowserToPause(5);
		return executeAndReturnStatus(() -> homepagePage.popUpCloseButtonWait());
	}
}
