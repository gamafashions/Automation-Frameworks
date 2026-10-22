package StepDefinitions;

import java.sql.DriverManager;

import Utilities.TestUtilities;
import io.cucumber.java.en.Given;

public class ParentStepDefs extends TestUtilities{
	@Given("I launch url and conirm login page")
	public void iLaunchUrlAndConirmLoginPage() {
		launchUrl("https://www.facebook.com/");
		
	}
}
