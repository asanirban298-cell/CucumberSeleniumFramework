package stepDefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Then;
import pageObjects.CartPage;
import utils.TestContextSetup;

public class CartPageStepDefinition {

	TestContextSetup testContextSetup;
	CartPage cartPage;

	public CartPageStepDefinition(TestContextSetup testContextSetup) {

		this.testContextSetup = testContextSetup;
		this.cartPage = testContextSetup.pageObjectManager.getCartPage();

	}

	@Then("validate product name and quantity in cart page")
	public void validate_product_name_and_quantity_in_cart_page() {

		String tableProdName = cartPage.getProductName();
		Assert.assertEquals(tableProdName, testContextSetup.landingPageProductName);
		Assert.assertTrue(cartPage.verifyPromoBtn());
		Assert.assertTrue(cartPage.verifyPlaceOrder());
	}

}
