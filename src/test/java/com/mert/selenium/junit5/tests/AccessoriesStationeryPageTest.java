package com.mert.selenium.junit5.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import com.mert.selenium.junit5.base.BaseTest;
import com.mert.selenium.junit5.pages.AccessoriesStationeryPage;

public class AccessoriesStationeryPageTest  extends BaseTest{

	private AccessoriesStationeryPage accessoriesStationeryPage;

    @BeforeEach
    public void initPage() {
    	accessoriesStationeryPage = new AccessoriesStationeryPage(getWebDriver());
    }
    
    @Test
    @Order(0)
    public void MyStore_AccessoriesStationeryPage_OnsiteExperiment_False_01() {
        Boolean isTrue = accessoriesStationeryPage.accessoriesStationeryPagePopUpNotWait();
        Assertions.assertFalse(isTrue, "Accessories Stationery sayfasında popup aktif oldu.");
    }
}
