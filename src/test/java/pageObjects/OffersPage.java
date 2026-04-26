package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OffersPage {

	public WebDriver driver;

	By searchTextBox = By.xpath("//input[@type = 'search']");
	By product = By.xpath("//tr/td[1]");

	public OffersPage(WebDriver driver) {

		this.driver = driver;

	}

	public void searchForProduct(String name) {

		driver.findElement(searchTextBox).sendKeys(name);

	}

	public String getProductName() {

		return driver.findElement(product).getText();

	}
}
