package com.mert.selenium.junit5.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import com.mert.selenium.junit5.base.BaseTest;
import com.mert.selenium.junit5.pages.SingInPage;

public class SingInPageTest  extends BaseTest{

	private SingInPage singInPage;

    @BeforeEach
    public void initPage() {
    	singInPage = new SingInPage(getWebDriver());
    }
    
    @Test
    @Order(0)
    public void MyStore_SingInPage_OnsiteExperiment_False_01() {
        Boolean isTrue = singInPage.singInPopUpNotWait();
        Assertions.assertFalse(isTrue, "Sing In sayfasında popup aktif oldu.");
    }
}