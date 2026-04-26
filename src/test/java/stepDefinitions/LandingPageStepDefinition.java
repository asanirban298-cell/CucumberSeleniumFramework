package stepDefinitions;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.LandingPage;
import pageObjects.PageObjectManager;
import utils.TestContextSetup;

public class LandingPageStepDefinition {

	public WebDriver driver;
	TestContextSetup testContextSetup;
	LandingPage landingPage;

	public LandingPageStepDefinition(TestContextSetup testContextSetup) {

		this.testContextSetup = testContextSetup;
		this.landingPage = testContextSetup.pageObjectManager.getLandingPage();

	}

	@Given("user is on GreenKart landing page")
	public void user_is_on_green_kart_landing_page() {

		Assert.assertTrue(landingPage.getPageTitle().contains("GreenKart"));

	}

	@When("user searched with partial search text {string} and extracted actual name of product")
	public void user_searched_with_partial_search_text_and_extracted_actual_name_of_product(String partialText)
			throws InterruptedException {

		landingPage.searchForProduct(partialText);
		Thread.sleep(3000);
		testContextSetup.landingPageProductName = landingPage.getProductName();
		System.out.println(testContextSetup.landingPageProductName + " is extracted from homepage");
		landingPage.clickOffersLink();

	}

	@Then("user selected the quantity {int} and goes to cart page")
	public void user_selected_the_quantity_and_goes_to_cart_page(int quantity) {

		testContextSetup.quantity = quantity;
		landingPage.selectQuantity(testContextSetup.quantity);
		landingPage.clickAddToCartButton();
		landingPage.clickCartButton();
		landingPage.clickCheckoutButton();

	}

}
