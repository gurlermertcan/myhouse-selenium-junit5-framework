package com.mert.selenium.junit5.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import com.mert.selenium.junit5.base.BaseTest;
import com.mert.selenium.junit5.pages.YourAccountAddressesPage;

public class YourAccountAddressesPageTest  extends BaseTest{

	private YourAccountAddressesPage yourAccountAddressesPage;

    @BeforeEach
    public void initPage() {
    	yourAccountAddressesPage = new YourAccountAddressesPage(getWebDriver());
    }
    
    @Test
    @Order(0)
    public void MyStore_yourAccountAddressesPage_OnsiteExperiment_False_01() {
        Boolean isTrue = yourAccountAddressesPage.yourAccountAddressesPagePopUpNotWait();
        Assertions.assertFalse(isTrue, "Your Account Personal Info sayfasında popup aktif oldu.");
    }
}