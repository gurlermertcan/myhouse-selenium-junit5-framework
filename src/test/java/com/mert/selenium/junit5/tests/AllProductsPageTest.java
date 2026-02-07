package com.mert.selenium.junit5.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import com.mert.selenium.junit5.base.BaseTest;
import com.mert.selenium.junit5.pages.AllProductsPage;

public class AllProductsPageTest  extends BaseTest{

	private AllProductsPage allProductsPage;

    @BeforeEach
    public void initPage() {
    	allProductsPage = new AllProductsPage(getWebDriver());
    }
    
    @Test
    @Order(0)
    public void MyStore_AllProductsPage_OnsiteExperiment_False_01() {
        Boolean isTrue = allProductsPage.allProductsPagePopUpNotWait();
        Assertions.assertFalse(isTrue, "All Products sayfasında popup aktif oldu.");
    }
}