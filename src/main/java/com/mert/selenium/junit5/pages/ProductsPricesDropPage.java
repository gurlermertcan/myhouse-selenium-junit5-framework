package com.mert.selenium.junit5.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class ProductsPricesDropPage extends BasePage{
	
	private HomepagePage homepagePage;
	
	public ProductsPricesDropPage(WebDriver webDriver) {
		super(webDriver);
		PageFactory.initElements(webDriver, this);
		homepagePage = new HomepagePage(webDriver);
	}

	public Boolean productsPricesDropPagePopUpNotWait(){
		homepagePage.createCookie();
		homepagePage.productsPricesDropButtonWaitClick();
		waitForBrowserToPause(5);
		return executeAndReturnStatus(() -> homepagePage.popUpCloseButtonWait());
	}
}
