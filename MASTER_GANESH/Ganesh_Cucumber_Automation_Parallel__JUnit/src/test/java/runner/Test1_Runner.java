package runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "C:\\Users\\Lenovo\\eclipse-workspace\\Ganesh\\Cucumber_Automation_Parallel__JUnit_Ganesh\\src\\test\\resources\\Features",
glue = {"stepDefinition","hooks"},snippets = io.cucumber.junit.CucumberOptions.SnippetType.CAMELCASE,plugin = {"timeline:target/timeline-report"})

public class Test1_Runner {
	

}
