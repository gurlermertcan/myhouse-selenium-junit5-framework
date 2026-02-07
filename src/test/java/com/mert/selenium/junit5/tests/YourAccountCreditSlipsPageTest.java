package com.mert.selenium.junit5.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import com.mert.selenium.junit5.base.BaseTest;
import com.mert.selenium.junit5.pages.YourAccountCreditSlipsPage;

public class YourAccountCreditSlipsPageTest  extends BaseTest{

	private YourAccountCreditSlipsPage yourAccountCreditSlipsPage;

    @BeforeEach
    public void initPage() {
    	yourAccountCreditSlipsPage = new YourAccountCreditSlipsPage(getWebDriver());
    }
    
    @Test
    @Order(0)
    public void MyStore_yourAccountCreditSlipsPage_OnsiteExperiment_False_01() {
        Boolean isTrue = yourAccountCreditSlipsPage.yourAccountCreditSlipsPagePopUpNotWait();
        Assertions.assertFalse(isTrue, "Your Account Credit Slips sayfasında popup aktif oldu.");
    }
}