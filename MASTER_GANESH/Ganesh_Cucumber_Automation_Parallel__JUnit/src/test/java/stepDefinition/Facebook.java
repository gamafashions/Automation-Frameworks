package stepDefinition;

import org.openqa.selenium.By;

import hooks.Base;
import io.cucumber.java.en.When;

public class Facebook extends Base{


	@When("I enter {string} and {string}")
	public   void iEnterAnd(String string, String string2) {
		local.get().findElement(By.id("email")).sendKeys(string);
		local.get().findElement(By.id("pass")).sendKeys(string2);

	}

	@When("I click login")
	public   void iClickLogin() {
		System.out.println("done");

	}

}
