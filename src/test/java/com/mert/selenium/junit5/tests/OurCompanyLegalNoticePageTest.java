package com.mert.selenium.junit5.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import com.mert.selenium.junit5.base.BaseTest;
import com.mert.selenium.junit5.pages.OurCompanyLegalNoticePage;

public class OurCompanyLegalNoticePageTest  extends BaseTest{

	private OurCompanyLegalNoticePage ourCompanyLegalNoticePage;

    @BeforeEach
    public void initPage() {
    	ourCompanyLegalNoticePage = new OurCompanyLegalNoticePage(getWebDriver());
    }
    
    @Test
    @Order(0)
    public void MyStore_OurCompanyLegalNoticePage_OnsiteExperiment_False_01() {
        Boolean isTrue = ourCompanyLegalNoticePage.ourCompanyLegalNoticePagePopUpNotWait();
        Assertions.assertFalse(isTrue, "Our Company Legal Notice sayfasında popup aktif oldu.");
    }
}