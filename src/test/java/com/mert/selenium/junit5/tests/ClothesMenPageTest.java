package com.mert.selenium.junit5.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import com.mert.selenium.junit5.base.BaseTest;
import com.mert.selenium.junit5.pages.ClothesMenPage;

public class ClothesMenPageTest  extends BaseTest{

	private ClothesMenPage clothesMenPage;

    @BeforeEach
    public void initPage() {
    	clothesMenPage = new ClothesMenPage(getWebDriver());
    }
    
    @Test
    @Order(0)
    public void MyStore_ClothesMenPage_OnsiteExperiment_False_01() {
        Boolean isTrue = clothesMenPage.clothesMenPagePopUpNotWait();
        Assertions.assertFalse(isTrue, "Clothes Men sayfasında popup aktif oldu.");
    }
}
