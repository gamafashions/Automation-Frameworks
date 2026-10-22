package Hooks;

import Utilities.Reusables;
import io.cucumber.java.After;
import io.cucumber.java.Before;


public class HooksClass extends Reusables {

//	WebDriver driver;

	@Before("@test1")
	private void beforeScenario() {
		System.out.println("test started");

	}

	@After
	private void afterScenario() {
		driver.close();
		System.out.println("test closed");
	}
}
