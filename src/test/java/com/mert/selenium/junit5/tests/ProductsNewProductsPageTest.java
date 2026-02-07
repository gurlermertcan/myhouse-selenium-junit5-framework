package com.mert.selenium.junit5.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import com.mert.selenium.junit5.base.BaseTest;
import com.mert.selenium.junit5.pages.ProductsNewProductsPage;

public class ProductsNewProductsPageTest  extends BaseTest{

	private ProductsNewProductsPage productsNewProductsPage;

    @BeforeEach
    public void initPage() {
    	productsNewProductsPage = new ProductsNewProductsPage(getWebDriver());
    }
    
    @Test
    @Order(0)
    public void MyStore_ProductsNewProductsPage_OnsiteExperiment_False_01() {
        Boolean isTrue = productsNewProductsPage.productsNewProductsPagePopUpNotWait();
        Assertions.assertFalse(isTrue, "Products New Products Page sayfasında popup aktif oldu.");
    }
}