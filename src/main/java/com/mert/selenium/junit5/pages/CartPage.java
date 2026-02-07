package com.mert.selenium.junit5.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.mert.selenium.junit5.config.SeleniumConfig;
import com.mert.selenium.junit5.utils.Log;

public class CartPage extends BasePage{

	private HomepagePage homepagePage;
	
	@FindBy(css = "button[class='btn btn-primary add-to-cart']")
	public WebElement addToCartButton;
	
	@FindBy(xpath = "//button[contains(text(),'Continue shopping')]")
	public WebElement continueShoppingButton;
	
	@FindBy(css = "li[class='cart-item'] input")
	public List<WebElement> productCartSizeInput;
			
	public CartPage(WebDriver webDriver) {
		super(webDriver);
		PageFactory.initElements(webDriver, this);
		homepagePage = new HomepagePage(webDriver);	
	}
	
	public void addToCartButtonWait() {
		wait(addToCartButton);
	}

	public void addToCartButtonWaitClick() {
		waitClick(addToCartButton);
		Log.info("Add To Cart button tıklandı.");
	}
	
	public void continueShoppingButtonWait() {
		wait(continueShoppingButton);		
	}

	public void continueShoppingButtonWaitClick() {
		waitClick(continueShoppingButton);
		Log.info("Add To Cart button tıklandı.");
	}
	
	public void productCartSizeInputWait(int number) {
		waitScrollToPage(productCartSizeInput.get(number));
	}

	public void productCartSizeInputWaitClick(int number) {
		waitClick(productCartSizeInput.get(number));
		Log.info("Product Size Input tıklandı.");
	}
	
	public String productCartSizeInputGetText(int number) {
		return waitGetText(productCartSizeInput.get(number));
	}
	
	public String productCartSizeInputWaitGetAttribute(int number, String value) {
		return waitGetAttribute(productCartSizeInput.get(number), value);
	}
	
	public void addARandomProductToTheCart() {
		for (int i = 0; i < homepagePage.products.size(); i++) {			
			homepagePage.productButtonWaitClick(i);
			addToCartButtonWaitClick();
			Boolean isTrue = executeAndReturnStatus(() -> continueShoppingButtonWait());
			if (isTrue == true) {
				homepagePage.continueShoppingButtonWaitClick();
				homepagePage.myStoreImageWaitClick();
				break;
			}else {
				goToLocation(SeleniumConfig.BASE_URL);
			}
		}
	}

	public Boolean cartPagePopUpNotWait(){
		homepagePage.createCookie();
		waitForBrowserToPause(5);
		homepagePage.cartButtonWaitClick();
		waitForBrowserToPause(5);
		return executeAndReturnStatus(() -> homepagePage.popUpCloseButtonWait());
	}
}
