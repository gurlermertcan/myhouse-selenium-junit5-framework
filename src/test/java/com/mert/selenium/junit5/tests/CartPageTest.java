package com.mert.selenium.junit5.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import com.mert.selenium.junit5.base.BaseTest;
import com.mert.selenium.junit5.pages.CartPage;

public class CartPageTest  extends BaseTest{

	private CartPage cartPage;

    @BeforeEach
    public void initPage() {
    	cartPage = new CartPage(getWebDriver());
    }
    
    @Test
    @Order(0)
    public void MyStore_CartPage_OnsiteExperiment_False_01() {
    	cartPage.addARandomProductToTheCart();
        Boolean isTrue = cartPage.cartPagePopUpNotWait();
        Assertions.assertFalse(isTrue, "Cart sayfasında popup aktif oldu.");
    }
}
