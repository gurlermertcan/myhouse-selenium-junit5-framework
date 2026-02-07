package com.mert.selenium.junit5.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import com.mert.selenium.junit5.base.BaseTest;
import com.mert.selenium.junit5.pages.OurCompanyContactUsPage;

public class OurCompanyContactUsPageTest  extends BaseTest{

	private OurCompanyContactUsPage ourCompanyContactUsPage;

    @BeforeEach
    public void initPage() {
    	ourCompanyContactUsPage = new OurCompanyContactUsPage(getWebDriver());
    }
    
    @Test
    @Order(0)
    public void MyStore_OurCompanyContactUsPage_OnsiteExperiment_False_01() {
        Boolean isTrue = ourCompanyContactUsPage.ourCompanyContactUsPagePopUpNotWait();
        Assertions.assertFalse(isTrue, "Our Company Contact Us sayfasında popup aktif oldu.");
    }
}