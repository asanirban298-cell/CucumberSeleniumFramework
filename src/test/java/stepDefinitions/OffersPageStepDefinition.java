package stepDefinitions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pageObjects.OffersPage;
import pageObjects.PageObjectManager;
import utils.TestContextSetup;

public class OffersPageStepDefinition {

	String offersPageProductName;
	TestContextSetup testContextSetup;

	public OffersPageStepDefinition(TestContextSetup testContextSetup) {

		this.testContextSetup = testContextSetup;
	}

	@Then("user searched with partial search text {string} in Top Deals page")
	public void user_searched_with_partial_search_text_in_top_deals_page(String partialText)
			throws InterruptedException {

		OffersPage offersPage = testContextSetup.pageObjectManager.getOffersPage();
		testContextSetup.genericUtils.switchToChildWindow();
		offersPage.searchForProduct(partialText);
		Thread.sleep(3000);
		offersPageProductName = offersPage.getProductName();

	}

	@And("validate product name in Top Deals page")
	public void validate_product_name_in_Top_Deals_page() {

		Assert.assertEquals(offersPageProductName, testContextSetup.landingPageProductName);

	}

}
