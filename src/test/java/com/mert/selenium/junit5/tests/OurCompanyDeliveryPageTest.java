package com.mert.selenium.junit5.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import com.mert.selenium.junit5.base.BaseTest;
import com.mert.selenium.junit5.pages.OurCompanyDeliveryPage;

public class OurCompanyDeliveryPageTest  extends BaseTest{

	private OurCompanyDeliveryPage ourCompanyDeliveryPage;

    @BeforeEach
    public void initPage() {
    	ourCompanyDeliveryPage = new OurCompanyDeliveryPage(getWebDriver());
    }
    
    @Test
    @Order(0)
    public void MyStore_OurCompanyDeliveryPage_OnsiteExperiment_False_01() {
        Boolean isTrue = ourCompanyDeliveryPage.ourCompanyDeliveryPagePopUpNotWait();
        Assertions.assertFalse(isTrue, "Our Company Delivery sayfasında popup aktif oldu.");
    }
}