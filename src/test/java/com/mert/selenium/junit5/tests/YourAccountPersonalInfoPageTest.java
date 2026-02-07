package com.mert.selenium.junit5.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import com.mert.selenium.junit5.base.BaseTest;
import com.mert.selenium.junit5.pages.YourAccountPersonalInfoPage;

public class YourAccountPersonalInfoPageTest  extends BaseTest{

	private YourAccountPersonalInfoPage yourAccountPersonalInfoPage;

    @BeforeEach
    public void initPage() {
    	yourAccountPersonalInfoPage = new YourAccountPersonalInfoPage(getWebDriver());
    }
    
    @Test
    @Order(0)
    public void MyStore_yourAccountPersonalInfoPage_OnsiteExperiment_False_01() {
        Boolean isTrue = yourAccountPersonalInfoPage.yourAccountPersonalInfoPagePopUpNotWait();
        Assertions.assertFalse(isTrue, "Your Account Personal Info sayfasında popup aktif oldu.");
    }
}