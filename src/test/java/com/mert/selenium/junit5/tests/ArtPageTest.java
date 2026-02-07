package com.mert.selenium.junit5.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import com.mert.selenium.junit5.base.BaseTest;
import com.mert.selenium.junit5.pages.ArtPage;

public class ArtPageTest  extends BaseTest{

	private ArtPage artPage;

    @BeforeEach
    public void initPage() {
    	artPage = new ArtPage(getWebDriver());
    }
    
    @Test
    @Order(0)
    public void MyStore_ArtPage_OnsiteExperiment_False_01() {
        Boolean isTrue = artPage.artPagePopUpNotWait();
        Assertions.assertFalse(isTrue, "Art sayfasında popup aktif oldu.");
    }
}