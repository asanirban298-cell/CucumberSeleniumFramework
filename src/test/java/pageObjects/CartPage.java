package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

	public WebDriver driver;
	public String productName;
	By tableProdName = By.xpath("//p[@class='product-name']");
	By buttonPlaceOrder = By.xpath("//button[contains(text(),'Place Order')]");
	By promoButton = By.cssSelector(".promoBtn");

	public CartPage(WebDriver driver) {

		this.driver = driver;

	}

	public String getProductName() {

		String productName = driver.findElement(tableProdName).getText().split("-")[0].trim();
		return productName;

	}

	public void clickPlaceOrderButton() {

		driver.findElement(buttonPlaceOrder).click();

	}

	public Boolean verifyPromoBtn() {

		return driver.findElement(promoButton).isDisplayed();

	}

	public Boolean verifyPlaceOrder() {

		return driver.findElement(buttonPlaceOrder).isDisplayed();

	}

}
