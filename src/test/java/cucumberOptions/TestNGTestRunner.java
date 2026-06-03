package cucumberOptions;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.FeatureWrapper;
import io.cucumber.testng.PickleWrapper;
import utils.Retry;

@CucumberOptions(features = "src/test/java/features", glue = "stepDefinitions", monochrome = true, dryRun = false, tags = "@OffersPage or @PlaceOrder", plugin = {
		"html:target/cucumber-report.html", "json:target/jsonReports/cucumber-report.json",
		"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:", "rerun:target/failed-scenarios.txt", "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm" })
public class TestNGTestRunner extends AbstractTestNGCucumberTests {

	@Override

	@DataProvider(parallel = true)
	public Object[][] scenarios() {

		return super.scenarios();

	}

	@Test(groups = "cucumber", description = "Runs Cucumber Scenarios", dataProvider = "scenarios", retryAnalyzer = Retry.class)
	@Override
	public void runScenario(PickleWrapper pickleWrapper, FeatureWrapper featureWrapper) {

		System.out.println("Retrying...");
		super.runScenario(pickleWrapper, featureWrapper);

	}

}
