package com.mert.selenium.junit5.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import com.mert.selenium.junit5.base.BaseTest;
import com.mert.selenium.junit5.pages.ClothesWomenPage;

public class ClothesWomenPageTest  extends BaseTest{

	private ClothesWomenPage clothesWomenPage;

    @BeforeEach
    public void initPage() {
    	clothesWomenPage = new ClothesWomenPage(getWebDriver());
    }
    
    @Test
    @Order(0)
    public void MyStore_ClothesWomenPage_OnsiteExperiment_False_01() {
        Boolean isTrue = clothesWomenPage.clothesWomenPopUpNotWait();
        Assertions.assertFalse(isTrue, "Clothes Women sayfasında popup aktif oldu.");
    }
}
