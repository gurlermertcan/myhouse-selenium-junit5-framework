package com.mert.selenium.junit5.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class ProductsBestSalesPage extends BasePage{
	
	private HomepagePage homepagePage;
	
	public ProductsBestSalesPage(WebDriver webDriver) {
		super(webDriver);
		PageFactory.initElements(webDriver, this);
		homepagePage = new HomepagePage(webDriver);
	}

	public Boolean productsBestSalesPagePopUpNotWait(){
		homepagePage.createCookie();
		homepagePage.productsBestSalesButtonWaitClick();
		waitForBrowserToPause(5);
		return executeAndReturnStatus(() -> homepagePage.popUpCloseButtonWait());
	}
}
