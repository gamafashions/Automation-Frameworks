package Execution;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.testng.AbstractTestNGCucumberTests;

@RunWith(Cucumber.class)
@io.cucumber.junit.CucumberOptions(
		features="C:\\Users\\Lenovo\\eclipse-workspace\\Ganesh\\Cucumber_TestNg_Junit_Ganesh\\Features" ,
		glue={"Stepdefs","Hooks"},
//		tags ="@Login",
//		dryRun =true,
		dryRun =false
		
		
		)
public class TestRunner extends AbstractTestNGCucumberTests {
	

}
