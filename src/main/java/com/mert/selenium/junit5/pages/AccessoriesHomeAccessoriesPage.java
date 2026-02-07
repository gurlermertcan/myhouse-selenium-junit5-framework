package com.mert.selenium.junit5.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class AccessoriesHomeAccessoriesPage extends BasePage{

	private HomepagePage homepagePage;
	
	public AccessoriesHomeAccessoriesPage(WebDriver webDriver) {
		super(webDriver);
		PageFactory.initElements(webDriver, this);
		homepagePage = new HomepagePage(webDriver);
	}

	public Boolean accessoriesHomeAccessoriesPagePopUpNotWait(){
		homepagePage.createCookie();
		homepagePage.accessoriesButtonWaitMoveToElement();
		homepagePage.accessoriesHomeAccessoriesButtonWaitClick();
		waitForBrowserToPause(5);
		return executeAndReturnStatus(() -> homepagePage.popUpCloseButtonWait());
	}
}
