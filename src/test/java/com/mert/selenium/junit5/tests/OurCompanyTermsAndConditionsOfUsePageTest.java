package com.mert.selenium.junit5.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import com.mert.selenium.junit5.base.BaseTest;
import com.mert.selenium.junit5.pages.OurCompanyTermsAndConditionsOfUsePage;

public class OurCompanyTermsAndConditionsOfUsePageTest  extends BaseTest{

	private OurCompanyTermsAndConditionsOfUsePage ourCompanyTermsAndConditionsOfUsePage;

    @BeforeEach
    public void initPage() {
    	ourCompanyTermsAndConditionsOfUsePage = new OurCompanyTermsAndConditionsOfUsePage(getWebDriver());
    }
    
    @Test
    @Order(0)
    public void MyStore_OurCompanyTermsAndConditionsOfUsePage_OnsiteExperiment_False_01() {
        Boolean isTrue = ourCompanyTermsAndConditionsOfUsePage.ourCompanyTermsAndConditionsOfUsePagePopUpNotWait();
        Assertions.assertFalse(isTrue, "Our Company Terms And Conditions Of Use sayfasında popup aktif oldu.");
    }
}