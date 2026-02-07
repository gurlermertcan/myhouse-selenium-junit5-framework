package com.mert.selenium.junit5.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import com.mert.selenium.junit5.base.BaseTest;
import com.mert.selenium.junit5.pages.OurCompanySecurePaymentPage;

public class OurCompanySecurePaymentPageTest  extends BaseTest{

	private OurCompanySecurePaymentPage ourCompanySecurePaymentPage;

    @BeforeEach
    public void initPage() {
    	ourCompanySecurePaymentPage = new OurCompanySecurePaymentPage(getWebDriver());
    }
    
    @Test
    @Order(0)
    public void MyStore_OurCompanySecurePaymentPage_OnsiteExperiment_False_01() {
        Boolean isTrue = ourCompanySecurePaymentPage.ourCompanySecurePaymentPagePopUpNotWait();
        Assertions.assertFalse(isTrue, "Our Company Secure Payment sayfasında popup aktif oldu.");
    }
}