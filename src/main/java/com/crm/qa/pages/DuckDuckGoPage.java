package com.crm.qa.pages;

import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.qa.base.TestBase;

public class DuckDuckGoPage extends TestBase {

	private static final String DUCKDUCKGO_URL = "https://duckduckgo.com/";

	@FindBy(id = "searchbox_input")
	WebElement searchInput;

	@FindBy(xpath = "//*[@id=\"searchbox_homepage\"]//*[@type=\"submit\"]")
	WebElement searchSubmitBtn;

	@FindBy(xpath = "//*[@data-testid=\"mainline\"]//*[@data-testid=\"result\"]")
	List<WebElement> resultsList;

	public DuckDuckGoPage() {
		PageFactory.initElements(driver, this);
	}

	public void openDuckDuckGo() {
		driver.get(DUCKDUCKGO_URL);
	}

	public void enterSearchQuery(String query) {
		searchInput.clear();
		searchInput.sendKeys(query);
	}

	public void clickSearch() {
		try {
			searchSubmitBtn.click();
		} catch (Exception e) {
			searchInput.sendKeys(Keys.ENTER);
		}
	}

	public void searchFor(String query) {
		enterSearchQuery(query);
		clickSearch();
	}

	public boolean areResultsDisplayed() {
		try {
			if (resultsList == null || resultsList.size() == 0) {
				return false;
			}
			return resultsList.get(0).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}
}
