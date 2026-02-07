package com.mert.selenium.junit5.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.Dimension;

import com.mert.selenium.junit5.base.BaseTest;
import com.mert.selenium.junit5.pages.CartPage;
import com.mert.selenium.junit5.pages.HomepagePage;

public class HomepagePageTest extends BaseTest{
	
	private HomepagePage homepagePage;
	
	private CartPage cartPage;

    @BeforeEach
    public void initPage() {
        homepagePage = new HomepagePage(getWebDriver());
        cartPage = new CartPage(getWebDriver());
    }

    @Test
    @Order(0)
    public void MyStore_HomepagePage_OnsiteExperiment_True_01() {
        Boolean isTrue = homepagePage.homepagePagePopUpWait();
        Assertions.assertTrue(isTrue, "PopUp görünür olmadı.");
    }

    @ParameterizedTest(name = "{index} - {0}")
    @MethodSource("com.mert.selenium.junit5.data.Viewports#viewports")
    @Order(1)
    public void MyStore_HomepagePage_OnsiteExperiment_True_02(Dimension viewport) {
        Boolean isTrue = homepagePage.homepagePagePopUpClose(viewport);
        Assertions.assertFalse(isTrue, "Homepage sayfasında popup x tuşuna tıklanmasına rağmen kapanmadı.");
    }
    
    @Test
    @Order(2)
    public void MyStore_HomepagePage_OnsiteExperiment_True_03() {
    	homepagePage.createCookie();
    	String popUpProductName = homepagePage.popUpProductNameWaitGetText();
    	Boolean isTrue = homepagePage.homepagePopUpProductName(popUpProductName);
    	Assertions.assertTrue(isTrue, "Homepage sayfasında popup içindeki ürünün ismi listede bulunamadı.");
    }
    
    @Test
    @Order(3)
    public void MyStore_HomepagePage_OnsiteExperiment_True_04() {
    	homepagePage.createCookie();
    	String popUpProductName = homepagePage.popUpProductNameWaitGetText();
    	String popUpProductPrice = homepagePage.popUpProductPriceWaitGetText();
    	String productPrice = homepagePage.homepagePopUpProductPrice(popUpProductName);
    	String popUpCurrency = homepagePage.extractCurrency(popUpProductPrice);
    	String productCurrency = homepagePage.extractCurrency(productPrice);
    	Assertions.assertEquals(
    	        popUpCurrency, 
    	        productCurrency, 
    	        "Para birimi → PopUp: " + popUpCurrency + ", Product: " + productCurrency
    	);

    }
    
    @Test
    @Order(4)
    public void MyStore_HomepagePage_OnsiteExperiment_True_05() {
    	homepagePage.createCookie();
    	String popUpProductName = homepagePage.popUpProductNameWaitGetText();
    	String popUpProductPrice = homepagePage.popUpProductPriceWaitGetText();
    	String productPrice = homepagePage.homepagePopUpProductPrice(popUpProductName);
    	Double popUpAmount = homepagePage.extractAmount(popUpProductPrice);
    	Double productAmount = homepagePage.extractAmount(productPrice);
    	Assertions.assertEquals(
    	        popUpAmount, 
    	        productAmount, 
    	        "Tutar uyuşmazlığı => PopUp: " + popUpAmount + ", Product: " + productAmount
    	);
    }
    
    @Test
    @Order(5)
    public void MyStore_HomepagePage_OnsiteExperiment_True_06() {
    	homepagePage.createCookie();
    	String popUpProductName = homepagePage.popUpProductNameWaitGetText();
    	String popUpProductImageAttribute = homepagePage.extractFileName(homepagePage.popUpProductCartCountWaitGetAttribute("src"));
    	String productImageAttribute = homepagePage.extractFileName(homepagePage.homepagePopUpProductImageAttribute(popUpProductName));
    	Assertions.assertEquals(popUpProductImageAttribute,
    			productImageAttribute,
    			"Resim isimleri => PopUp: " + popUpProductImageAttribute + ", Product: " + productImageAttribute
    	);
    }
    
    @Test
    @Order(6)
    public void MyStore_HomepagePage_OnsiteExperiment_True_07() {
    	homepagePage.createCookie();
    	String cartCount = homepagePage.cartCountWaitGetText();
    	cartPage.addARandomProductToTheCart();
    	String popUpProductCartCount = homepagePage.popUpProductCartCountWaitGetText();
    	homepagePage.cartButtonWaitClick();
    	String productCartCount = cartPage.productCartSizeInputWaitGetAttribute(0, "value");
    	Assertions.assertEquals(cartCount,"(0)", "Başlangıçta ürün sayısı 0 olmadığı için test yapılamaz.");
    	Assertions.assertEquals(popUpProductCartCount,
    			"CART COUNT (" + productCartCount + ")",
    			"Ürün sayıları eşit değil => PopUp: " + popUpProductCartCount + ", Product: CART COUNT (" + productCartCount +")"
    	);
    }
     
    @ParameterizedTest(name = "{index} - {0}")
    @MethodSource("com.mert.selenium.junit5.data.Viewports#viewports")
    @Order(7)
    public void MyStore_HomepagePage_OnsiteExperiment_True_08(Dimension viewport) {
    	homepagePage.setMaximizeWindow();
    	homepagePage.createCookie();
    	String beforeCartCount = homepagePage.cartCountGetText();
    	homepagePage.setViewport(viewport);
    	homepagePage.popUpAddToCardButtonWaitClick();
    	String afterCartCount = homepagePage.cartCountGetText();
    	Boolean isTrue = homepagePage.isCartButtonWait();
    	Assertions.assertTrue(isTrue,"Cart butonu tıklanabilir olmadığından içerde ürün olmadığı anlaşıldı.");
    	Assertions.assertNotEquals(beforeCartCount,
    			afterCartCount,
    			"Button tıklama öncesi: " + beforeCartCount + ", Button tıklama sonrası: " + afterCartCount
    	);
    }
    
    @ParameterizedTest(name = "{index} - {0}")
    @MethodSource("com.mert.selenium.junit5.data.Viewports#viewports")
    @Order(8)
    public void MyStore_HomepagePage_OnsiteExperiment_True_09(Dimension viewport) {
    	homepagePage.setMaximizeWindow();
    	Boolean isTrue = homepagePage.isDialogCentered(viewport);
    	Assertions.assertTrue(isTrue,  "Ölçekte popup ortalanmadı.");
    }
  
    @ParameterizedTest(name = "{index} - {0}")
    @MethodSource("com.mert.selenium.junit5.data.Viewports#viewports")
    @Order(9)
    public void MyStore_HomepagePage_OnsiteExperiment_True_10(Dimension viewport) {
    	Boolean isTrue = homepagePage.isElementResponsive(viewport);
    	Assertions.assertTrue(isTrue,  "Ölçekte popup responsive değil.");
    }
    
    @Test
    @Order(10)
    public void MyStore_HomepagePage_OnsiteExperiment_False_01() {
        Boolean isTrue = homepagePage.homepagePagePopUpNotWait();
        Assertions.assertTrue(isTrue, "Homepage sayfasında işlem yapılmadan popup aktif oldu.");
    }
    
}
