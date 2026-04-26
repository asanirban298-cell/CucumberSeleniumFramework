package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPage {

	public WebDriver driver;
	By searchTextBox = By.xpath("//input[@type = 'search']");
	By product = By.cssSelector("h4.product-name");
	By offersLink = By.linkText("Top Deals");
	By incrementButton = By.xpath("//a[@class='increment']");
	By buttonAddToCart = By.xpath("//button[contains(text(),'ADD TO CART')]");
	By buttonCart = By.xpath("//img[@alt='Cart']");
	By buttonCheckout = By.xpath("//button[contains(text(),'PROCEED TO CHECKOUT')]");

	public LandingPage(WebDriver driver) {

		this.driver = driver;

	}

	public void searchForProduct(String name) {

		driver.findElement(searchTextBox).sendKeys(name);

	}

	public String getProductName() {

		return driver.findElement(product).getText().split("-")[0].trim();

	}

	public void clickOffersLink() {

		driver.findElement(offersLink).click();

	}

	public void selectQuantity(int quantity) {

		for (int i = 1; i <= quantity - 1; i++) {
			driver.findElement(incrementButton).click();
		}

	}

	public void clickAddToCartButton() {

		driver.findElement(buttonAddToCart).click();

	}

	public void clickCartButton() {

		driver.findElement(buttonCart).click();

	}

	public void clickCheckoutButton() {

		driver.findElement(buttonCheckout).click();

	}
	
	public String getPageTitle() {

		return driver.getTitle();

	}

}
