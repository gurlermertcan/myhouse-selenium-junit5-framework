package com.mert.selenium.junit5.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.mert.selenium.junit5.config.JavascriptConfig;
import com.mert.selenium.junit5.utils.Log;

public class HomepagePage extends BasePage {

	String amountRegex = "[^0-9,\\.]";
	
	@FindBy(css = "i[class='material-icons shopping-cart']")
	public WebElement cartImage;
	
	@FindBy(css = "span[class='cart-products-count']")
	public WebElement cartCount;
	
	@FindBy(css = "img[class='logo img-responsive']")
	public WebElement myStoreImage;

	@FindBy(css = "input[name='email']")
	public WebElement emailInput;

	@FindBy(css = "div[class='ins-popup']")
	public WebElement popUp;

	@FindBy(xpath = "(//div[@class='ins-infobox']//div[@class='ins-title'])[2]")
	public WebElement popUpProductName;

	@FindBy(xpath = "(//div[@class='ins-infobox']//div[@class='ins-price'])[2]")
	public WebElement popUpProductPrice;

	@FindBy(xpath = "(//div[@class='ins-infobox']//div[@class='ins-cart-count'])[2]")
	public WebElement popUpProductCartCount;
	
	@FindBy(xpath = "(//div[@class='ins-popup']//div[@class='ins-image']//img[@class='ins-imagee'])[2]")
	public WebElement popUpProductImage;

	@FindBy(css = "button[class='ins-close']")
	public WebElement popUpCloseButton;

	@FindBy(xpath = "(//div[@class='ins-btn btn btn-primary add-to-cart'])[2]")
	public WebElement popUpAddToCardButton;		
	
	@FindBy(css = "button[class='btn btn-primary add-to-cart']")
	public WebElement addToCartButton;

	@FindBy(xpath = "//button[contains(text(),'Continue shopping')]")
	public WebElement continueShoppingButton;

	@FindBy(css = "div[class='products'] h3[class='h3 product-title'] > a")
	public List<WebElement> products;

	@FindBy(css = "a[class='quick-view']")
	public List<WebElement> quickView;

	@FindBy(css = "div[id='contact-link']")
	public WebElement contantUsButton;

	@FindBy(css = "div[class='user-info']")
	public WebElement singInButton;

	@FindBy(css = "div[class='blockcart cart-preview active']")
	public WebElement cartButton;

	@FindBy(css = "li[id='category-3']")
	public WebElement clothesButton;

	@FindBy(css = "li[id='category-4']")
	public WebElement clothesMenButton;

	@FindBy(css = "li[id='category-5']")
	public WebElement clothesWomenButton;

	@FindBy(css = "li[id='category-6']")
	public WebElement accessoriesButton;

	@FindBy(css = "li[id='category-7']")
	public WebElement accessoriesStationeryButton;

	@FindBy(css = "li[id='category-8']")
	public WebElement accessoriesHomeAccessoriesButton;

	@FindBy(css = "li[id='category-9']")
	public WebElement artButton;

	@FindBy(xpath = "//a[contains(text(),'All products')]")
	public WebElement allProducts;

	@FindBy(xpath = "//a[contains(text(),'Prices drop')]")
	public WebElement productsPricesDropButton;

	@FindBy(xpath = "//a[contains(text(),'New products')]")
	public WebElement productsNewProductsButton;

	@FindBy(xpath = "//a[contains(text(),'Best sales')]")
	public WebElement productsBestSalesButton;

	@FindBy(xpath = "//a[contains(text(),'Delivery')]")
	public WebElement ourCompanyDeliveryButton;

	@FindBy(xpath = "//a[contains(text(),'Legal Notice')]")
	public WebElement ourCompanyLegalNoticeButton;

	@FindBy(xpath = "//a[contains(text(),'Terms and conditions of use')]")
	public WebElement ourCompanyTermsAndConditionsOfUseButton;

	@FindBy(xpath = "//a[contains(text(),'About us')]")
	public WebElement ourCompanyAboutUsButton;

	@FindBy(xpath = "//a[contains(text(),'Secure payment')]")
	public WebElement ourCompanySecurePaymentButton;

	@FindBy(xpath = "//a[contains(text(),'Contact us')]")
	public WebElement ourCompanyContactUsButton;

	@FindBy(xpath = "//a[contains(text(),'Personal info')]")
	public WebElement yourAccountPersonalInfoButton;

	@FindBy(xpath = "//a[contains(text(),'Orders')]")
	public WebElement yourAccountOrdersButton;

	@FindBy(xpath = "//a[contains(text(),'Credit slips')]")
	public WebElement yourAccountCreditSlipsButton;

	@FindBy(xpath = "//a[contains(text(),'Addresses')]")
	public WebElement yourAccountAddressesButton;

	By productName = By.cssSelector("article[data-id-product='?'] h3[class='h3 product-title'] > a");

	By productPrice = By.cssSelector(
			"article[data-id-product='?'] div[class='product-price-and-shipping'] > span[class='price']");

	By productCartCount = By.cssSelector(
			"article[data-id-product='?'] div[class='product-price-and-shipping'] > span[class='discount-percentage discount-product']");
	
	By productImage = By.cssSelector(
			"article[data-id-product='?'] div[class='thumbnail-container'] > a > img");

	public HomepagePage(WebDriver webDriver) {
		super(webDriver);
		PageFactory.initElements(webDriver, this);
	}
	
	public void setViewport(Dimension dimension) {
		super.setViewport(dimension);
	}
	
	public void setMaximizeWindow() {
		super.setMaximizeWindow();
	}
	
	public String findTheRecommendedProductId(String productName) {
		for (int i = 0; i < products.size(); i++) {
			String productsNameGetText = getText(products.get(i));
			if (productsNameGetText.equalsIgnoreCase(productName)) {
				return String.valueOf(i + 1);
			}
		}
		new RuntimeException("Ürün adı: " + productName + " bulunamadı.");
		return "-1";
	}
	
	public String extractCurrency(String text) {
		if (text.contains("TL")) {
			return "TL";
		} else if (text.contains("$")) {
			return "$";
		} else {
			return "";
		}
	}

	public double extractAmount(String text) {
		String cleaned = text.replaceAll(amountRegex, "");
		return Double.parseDouble(cleaned);
	}
	
	public String extractFileName(String url) {
	    if (url == null || !url.contains("/")) return "";
	    return url.substring(url.lastIndexOf("/") + 1);
	}
	
	public void createCookie() {
		productButtonWaitClick(0);
		waitForBrowserToPause(5);
		productsPricesDropButtonWait();
		waitForBrowserToPause(5);
		myStoreImageWaitClick();
	}

	public void closeCookie() {
		Boolean isTrue = executeAndReturnStatus(() -> popUpCloseButtonWait());
		if (isTrue) {
			executeAndReturnStatus(() -> popUpCloseButtonWaitClick());
			isTrue = executeAndReturnStatus(() -> popUpCloseButtonWait());
		}
		isTrue = executeAndReturnStatus(() -> popUpCloseButtonWait());
		if (isTrue) {
			Log.info("Cookie kapatıldı.");
		} else {
			Log.info("Cookie kapatılmadı.");
		}
	}

	public void deleteCookie() {
		javascriptExecuteScript(JavascriptConfig.LOCAL_STORAGE_JAVASCRIPTS);
		javascriptExecuteScript(JavascriptConfig.SESSION_STORAGE_JAVASCRIPTS);
	}
	
	public void cartCountImageWait() {
		wait(cartImage);
	}
	
	public void cartCountImageWaitClick() {
		waitClick(cartImage);
	}
	
	public String cartCountGetText() {
		return getText(cartCount);
	}
	
	public String cartCountWaitGetText() {
		return waitGetText(cartCount);
	}
	
	public void myStoreImageWait() {
		waitScrollToPage(myStoreImage);
	}

	public void myStoreImageWaitClick() {
		waitClick(myStoreImage);
		Log.info("My Store Image button tıklandı.");
	}

	public void productButtonWait(int number) {
		waitScrollToPage(products.get(number));
	}

	public void productButtonWaitClick(int number) {
		waitClick(products.get(number));
		Log.info("Product " + number + " button tıklandı.");
	}

	public void emailInputWait() {
		waitScrollToPage(emailInput);
	}

	public void emailInputWaitClick() {
		waitClick(emailInput);
		Log.info("Email button tıklandı.");
	}

	public void popUpWait() {
		waitScrollToPage(popUp);
	}

	public String popUpProductNameWaitGetText() {
		return waitGetText(popUpProductName);
	}

	public String popUpProductPriceWaitGetText() {
		return waitGetText(popUpProductPrice);
	}

	public String popUpProductCartCountWaitGetText() {
		return waitGetText(popUpProductCartCount);
	}
	public String popUpProductCartCountWaitGetAttribute(String value) {	
		return waitGetAttribute(popUpProductImage, value);
	}
	
	public void popUpCloseButtonWait() {
		waitScrollToPage(popUpCloseButton);
	}

	public void popUpCloseButtonWaitClick() {
		waitClick(popUpCloseButton);
		Log.info("PopUp button tıklandı.");
	}
	
	public void popUpAddToCardButtonWait() {
		waitScrollToPage(popUpAddToCardButton);
	}

	public void popUpAddToCardButtonWaitClick() {
		waitClick(popUpAddToCardButton);
		Log.info("PopUp Add To Card button tıklandı.");
	}

	public void addToCartButtonWait() {
		waitScrollToPage(addToCartButton);
	}

	public void addToCartButtonWaitClick() {
		waitClick(addToCartButton);
		Log.info("Add To Cart button tıklandı.");
	}

	public void continueShoppingButtonWait() {
		waitScrollToPage(continueShoppingButton);
	}

	public void continueShoppingButtonWaitClick() {
		waitClick(continueShoppingButton);
		Log.info("Add To Cart button tıklandı.");
	}

	public void contantUsButtonWait() {
		waitScrollToPage(contantUsButton);
	}

	public void contantUsButtonWaitClick() {
		waitClick(contantUsButton);
		Log.info("ContantUs button tıklandı.");
	}

	public void singInButtonWait() {
		waitScrollToPage(singInButton);
	}

	public void singInButtonWaitClick() {
		waitClick(singInButton);
		Log.info("Sing In button tıklandı.");
	}

	public void cartButtonWait() {
		waitScrollToPage(cartButton);
	}

	public void cartButtonWaitClick() {
		waitClick(cartButton);
		Log.info("Cart button tıklandı.");
	}

	public void clothesButtonWait() {
		waitScrollToPage(clothesButton);
	}

	public void clothesButtonWaitClick() {
		waitClick(clothesButton);
		Log.info("Clothes button tıklandı.");
	}

	public void clothesButtonWaitMoveToElement() {
		waitMoveToElement(clothesButton);
	}

	public void clothesMenButtonWait() {
		waitScrollToPage(clothesMenButton);
	}

	public void clothesMenButtonWaitClick() {
		waitClick(clothesMenButton);
		Log.info("Clothes Men button tıklandı.");
	}

	public void clothesWomenButtonWait() {
		waitScrollToPage(clothesWomenButton);
	}

	public void clothesWomenButtonWaitClick() {
		waitClick(clothesWomenButton);
		Log.info("Clothes Women button tıklandı.");
	}

	public void accessoriesButtonWait() {
		waitScrollToPage(accessoriesButton);
	}

	public void accessoriesButtonWaitClick() {
		waitClick(accessoriesButton);
		Log.info("Accessories Button button tıklandı.");
	}

	public void accessoriesButtonWaitMoveToElement() {
		waitMoveToElement(accessoriesButton);
	}

	public void accessoriesStationeryButtonWait() {
		waitScrollToPage(accessoriesStationeryButton);
	}

	public void accessoriesStationeryButtonWaitClick() {
		waitClick(accessoriesStationeryButton);
		Log.info("Accessories Stationery button tıklandı.");
	}

	public void accessoriesHomeAccessoriesButtonWait() {
		waitScrollToPage(accessoriesHomeAccessoriesButton);
	}

	public void accessoriesHomeAccessoriesButtonWaitClick() {
		waitClick(accessoriesHomeAccessoriesButton);
		Log.info("Accessories Home Accessories button tıklandı.");
	}

	public void artButtonWait() {
		waitScrollToPage(artButton);
	}

	public void artButtonWaitClick() {
		waitClick(artButton);
		Log.info("Art button tıklandı.");
	}

	public void allProductsButtonWait() {
		waitScrollToPage(allProducts);
	}

	public void allProductsButtonWaitClick() {
		waitClick(allProducts);
		Log.info("All Products button tıklandı.");
	}

	public void productsPricesDropButtonWait() {
		waitScrollToPage(productsPricesDropButton);
	}

	public void productsPricesDropButtonWaitClick() {
		waitClick(productsPricesDropButton);
		Log.info("Products Prices Drop Button tıklandı.");
	}

	public void productsNewProductsButtonWait() {
		waitScrollToPage(productsNewProductsButton);
	}

	public void productsNewProductsButtonWaitClick() {
		waitClick(productsNewProductsButton);
		Log.info("Products New Products Button button tıklandı.");
	}

	public void productsBestSalesButtonWait() {
		waitScrollToPage(productsBestSalesButton);
	}

	public void productsBestSalesButtonWaitClick() {
		waitClick(productsBestSalesButton);
		Log.info("Products Best Sales button tıklandı.");
	}

	public void ourCompanyDeliveryButtonWait() {
		waitScrollToPage(ourCompanyDeliveryButton);
	}

	public void ourCompanyDeliveryButtonWaitClick() {
		waitClick(ourCompanyDeliveryButton);
		Log.info("Your Company Delivery button tıklandı.");
	}

	public void ourCompanyLegalNoticeButtonWait() {
		waitScrollToPage(ourCompanyLegalNoticeButton);
	}

	public void ourCompanyLegalNoticeButtonWaitClick() {
		waitClick(ourCompanyLegalNoticeButton);
		Log.info("Our Company Legal Notice button tıklandı.");
	}

	public void ourCompanyTermsAndConditionsOfUseButtonWait() {
		waitScrollToPage(ourCompanyTermsAndConditionsOfUseButton);
	}

	public void ourCompanyTermsAndConditionsOfUseButtonWaitClick() {
		waitClick(ourCompanyTermsAndConditionsOfUseButton);
		Log.info("Our Company Terms And Conditions Of Use button tıklandı.");
	}

	public void ourCompanyAboutUsButtonWait() {
		waitScrollToPage(ourCompanyAboutUsButton);
	}

	public void ourCompanyAboutUsButtonWaitClick() {
		waitClick(ourCompanyAboutUsButton);
		Log.info("Our Company About Us button tıklandı.");
	}

	public void ourCompanySecurePaymentButtonWait() {
		waitScrollToPage(ourCompanySecurePaymentButton);
	}

	public void ourCompanySecurePaymentButtonWaitClick() {
		waitClick(ourCompanySecurePaymentButton);
		Log.info("Our Company Secure Payment button tıklandı.");
	}

	public void ourCompanyContactUsButtonWait() {
		waitScrollToPage(ourCompanyContactUsButton);
	}

	public void ourCompanyContactUsButtonWaitClick() {
		waitClick(ourCompanyContactUsButton);
		Log.info("Our Company Contact Us button tıklandı.");
	}

	public void yourAccountPersonalInfoButtonWait() {
		waitScrollToPage(yourAccountPersonalInfoButton);
	}

	public void yourAccountPersonalInfoButtonWaitClick() {
		waitClick(yourAccountPersonalInfoButton);
		Log.info("Your Account Personal Info button tıklandı.");
	}

	public void yourAccountOrdersButtonWait() {
		waitScrollToPage(yourAccountOrdersButton);
	}

	public void yourAccountOrdersButtonWaitClick() {
		waitClick(yourAccountOrdersButton);
		Log.info("Your Account Orders button tıklandı.");
	}

	public void yourAccountCreditSlipsButtonWait() {
		waitScrollToPage(yourAccountCreditSlipsButton);
	}

	public void yourAccountCreditSlipsButtonWaitClick() {
		waitClick(yourAccountCreditSlipsButton);
		Log.info("Our Account Credit Slips button tıklandı.");
	}

	public void yourAccountAddressesButtonWait() {
		waitScrollToPage(yourAccountAddressesButton);
	}

	public void yourAccountAddressesButtonWaitClick() {
		waitClick(yourAccountAddressesButton);
		Log.info("Our Account Addresses button tıklandı.");
	}

	public Boolean homepagePagePopUpWait() {
		createCookie();
		waitForBrowserToPause(5);
		return executeAndReturnStatus(() -> popUpCloseButtonWait());
	}

	public Boolean homepagePagePopUpNotWait() {
		deleteCookie();
		waitForBrowserToPause(5);
		boolean isTrue = executeAndReturnStatus(() -> popUpCloseButtonWait());
		if (!isTrue) {
			isTrue = true;
		}else {
			isTrue = false;
		}
		return isTrue;
	}

	public Boolean homepagePagePopUpClose(Dimension dimension) {
		setMaximizeWindow();
		createCookie();
		setViewport(dimension);
		waitForBrowserToPause(5);
		popUpCloseButtonWaitClick();
		return executeAndReturnStatus(() -> popUpCloseButtonWait());
	}

	public boolean homepagePopUpProductName(String productName) {
		return executeAndReturnStatus(() -> findTheRecommendedProductId(productName));
	}

	public String homepagePopUpProductPrice(String productName) {
		String productId = findTheRecommendedProductId(productName);
		this.productPrice = locatorBuilder(this.productPrice, productId);
		return waitGetText(this.productPrice);
	}
	
	public String homepagePopUpProductImageAttribute(String productName) {
		String productId = findTheRecommendedProductId(productName);
		this.productImage = locatorBuilder(this.productImage, productId);
		return getAttribute(this.productImage,"src");
	}

	public Boolean isDialogCentered(Dimension dimension) {
		createCookie();
		setViewport(dimension);
		waitForBrowserToPause(5);
		wait(popUp);
		popUpWait();
		return isElementCentered(popUp);
	}
	
	public Boolean isCartButtonWait(){
		return executeAndReturnStatus(() -> cartButtonWait());
	}
	
	public Boolean isElementResponsive(Dimension dimension) {
		setMaximizeWindow();
		createCookie();
		setViewport(dimension);
		waitForBrowserToPause(5);
		wait(popUp);
		popUpWait();
		return isElementResponsive(popUp);
	}
	
}