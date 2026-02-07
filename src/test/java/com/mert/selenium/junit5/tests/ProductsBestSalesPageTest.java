package com.mert.selenium.junit5.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import com.mert.selenium.junit5.base.BaseTest;
import com.mert.selenium.junit5.pages.ProductsBestSalesPage;

public class ProductsBestSalesPageTest  extends BaseTest{

	private ProductsBestSalesPage productsBestSalesPage;

    @BeforeEach
    public void initPage() {
    	productsBestSalesPage = new ProductsBestSalesPage(getWebDriver());
    }
    
    @Test
    @Order(0)
    public void MyStore_ProductsBestSalesPage_OnsiteExperiment_False_01() {
        Boolean isTrue = productsBestSalesPage.productsBestSalesPagePopUpNotWait();
        Assertions.assertFalse(isTrue, "Products New Products Page sayfasında popup aktif oldu.");
    }
}