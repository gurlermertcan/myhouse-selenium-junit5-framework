package com.mert.selenium.junit5.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import com.mert.selenium.junit5.base.BaseTest;
import com.mert.selenium.junit5.pages.ProductsPricesDropPage;

public class ProductsPricesDropPageTest  extends BaseTest{

	private ProductsPricesDropPage productsPricesDropPage;

    @BeforeEach
    public void initPage() {
    	productsPricesDropPage = new ProductsPricesDropPage(getWebDriver());
    }
    
    @Test
    @Order(0)
    public void MyStore_ProductsPricesDropPage_OnsiteExperiment_False_01() {
        Boolean isTrue = productsPricesDropPage.productsPricesDropPagePopUpNotWait();
        Assertions.assertFalse(isTrue, "Products Prices Drop sayfasında popup aktif oldu.");
    }
}