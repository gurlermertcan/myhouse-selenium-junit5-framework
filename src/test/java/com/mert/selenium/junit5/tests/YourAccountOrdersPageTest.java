package com.mert.selenium.junit5.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import com.mert.selenium.junit5.base.BaseTest;
import com.mert.selenium.junit5.pages.YourAccountOrdersPage;

public class YourAccountOrdersPageTest  extends BaseTest{

	private YourAccountOrdersPage yourAccountOrdersPage;

    @BeforeEach
    public void initPage() {
    	yourAccountOrdersPage = new YourAccountOrdersPage(getWebDriver());
    }
    
    @Test
    @Order(0)
    public void MyStore_yourAccountOrdersPage_OnsiteExperiment_False_01() {
        Boolean isTrue = yourAccountOrdersPage.yourAccountOrdersPagePopUpNotWait();
        Assertions.assertFalse(isTrue, "Your Account Orders sayfasında popup aktif oldu.");
    }
}