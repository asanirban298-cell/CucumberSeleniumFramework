package stepDefinitions;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;
import utils.TestContextSetup;

public class Hooks {

	TestContextSetup testContextSetup;

	public Hooks(TestContextSetup testContextSetup) {

		this.testContextSetup = testContextSetup;

	}

	@After
	public void AfterScenario() throws IOException {

		testContextSetup.testBase.WebDriverManager().quit();

	}

	@AfterStep(order=2)
	public void addScreenshot(Scenario scenario) throws IOException {

		WebDriver driver = testContextSetup.testBase.WebDriverManager();
		if (scenario.isFailed()) {

			File sourcePath = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			byte[] fileContent = FileUtils.readFileToByteArray(sourcePath);
			scenario.attach(fileContent, "image/png", "image");

		}

	}
	
	@AfterStep(order=1)
	public void addAllureScreenshot(io.cucumber.java.Scenario scenario) throws IOException {

		WebDriver driver = testContextSetup.testBase.WebDriverManager();
		if (scenario.isFailed()) {

			File sourcePath = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			byte[] fileContent = FileUtils.readFileToByteArray(sourcePath);
			Allure.addAttachment("Failed Scenario Screenshot", new ByteArrayInputStream(fileContent));
			

		}

	}

}
