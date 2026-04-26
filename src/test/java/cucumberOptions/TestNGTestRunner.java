package cucumberOptions;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/java/features", glue = "stepDefinitions", monochrome = true, dryRun = false, tags = "@OffersPage or @PlaceOrder", plugin = {
		"html:target/cucumber-report.html", "json:target/cucumber-report.json",
		"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:", "rerun:target/failed-scenarios.txt" })
public class TestNGTestRunner extends AbstractTestNGCucumberTests {

	@Override

	@DataProvider(parallel = true)
	public Object[][] scenarios() {

		return super.scenarios();

	}

}
