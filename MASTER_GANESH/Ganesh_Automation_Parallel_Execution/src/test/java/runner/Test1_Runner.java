package runner;

import org.testng.ITestContext;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.CucumberOptions.SnippetType;

@CucumberOptions(features = "src\\test\\resources\\Features", // Folder Of Feature File
		glue = { "StepDefinitions", "HooksManager" }, // Packages Of Stepdefinition
		snippets = SnippetType.CAMELCASE, // To Avoid Underscore In Methods
		dryRun = false, tags = "@para"
)

public class Test1_Runner extends AbstractTestNGCucumberTests {
	@Override
	@DataProvider(parallel = true)
	public Object[][] scenarios() {
		return super.scenarios();
	}

	@BeforeClass
	private void beforeClass(ITestContext context) {

		context.getCurrentXmlTest().getSuite().setDataProviderThreadCount(2);
	}
}
