package com.mert.selenium.junit5.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import com.mert.selenium.junit5.base.BaseTest;
import com.mert.selenium.junit5.pages.ContantUsPage;

public class ContantUsPageTest  extends BaseTest{

	private ContantUsPage contantUsPage;

    @BeforeEach
    public void initPage() {
    	contantUsPage = new ContantUsPage(getWebDriver());
    }
    
    @Test
    @Order(0)
    public void MyStore_ContantUsPage_OnsiteExperiment_False_01() {
        Boolean isTrue = contantUsPage.contantUsPagePopUpNotWait();
        Assertions.assertFalse(isTrue, "Contant Us Page sayfasında popup aktif oldu.");
    }
}
