package com.mert.selenium.junit5.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class ProductsNewProductsPage extends BasePage{
	
	private HomepagePage homepagePage;
	
	public ProductsNewProductsPage(WebDriver webDriver) {
		super(webDriver);
		PageFactory.initElements(webDriver, this);
		homepagePage = new HomepagePage(webDriver);
	}

	public Boolean productsNewProductsPagePopUpNotWait(){
		homepagePage.createCookie();
		homepagePage.productsNewProductsButtonWaitClick();
		waitForBrowserToPause(5);
		return executeAndReturnStatus(() -> homepagePage.popUpCloseButtonWait());
	}
}
