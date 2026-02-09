package com.crm.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.crm.qa.base.TestBase;
import com.crm.qa.pages.DuckDuckGoPage;

public class DuckDuckGoSearchTest extends TestBase {

	DuckDuckGoPage duckDuckGoPage;

	public DuckDuckGoSearchTest() {
		super();
	}

	@BeforeMethod
	public void setUp() {
		initialization();
		duckDuckGoPage = new DuckDuckGoPage();
	}

	@Test(priority = 1)
	public void searchSeleniumAndVerifyResultsTest() {
		duckDuckGoPage.openDuckDuckGo();
		duckDuckGoPage.searchFor("Selenium");
		Assert.assertTrue(duckDuckGoPage.areResultsDisplayed(), "Search results were not displayed");
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

}