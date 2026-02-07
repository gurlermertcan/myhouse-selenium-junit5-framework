package com.mert.selenium.junit5.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import com.mert.selenium.junit5.base.BaseTest;
import com.mert.selenium.junit5.pages.AccessoriesHomeAccessoriesPage;

public class AccessoriesHomeAccessoriesPageTest  extends BaseTest{

	private AccessoriesHomeAccessoriesPage accessoriesHomeAccessoriesPage;

    @BeforeEach
    public void initPage() {
    	accessoriesHomeAccessoriesPage = new AccessoriesHomeAccessoriesPage(getWebDriver());
    }
    
    @Test
    @Order(0)
    public void MyStore_AccessoriesHomeAccessoriesPage_OnsiteExperiment_False_01() {
        Boolean isTrue = accessoriesHomeAccessoriesPage.accessoriesHomeAccessoriesPagePopUpNotWait();
        Assertions.assertFalse(isTrue, "Accessories Home Accessories sayfasında popup aktif oldu.");
    }
}
