package StepDefinitions;

import PageObjectManager.PageManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class LoginStepDefs {
	@Given("I enter username")
	public void iEnterUsername() {
		PageManager.getInstance().loginPage.enterUser("ganesh");
	}
	@Given("I enter password")
	public void iEnterPassword() {
		PageManager.getInstance().loginPage.enterPassword("a");
	}
	
	@Given("I enter username {string}")
	public void iEnterUsername(String user) {
		PageManager.getInstance().loginPage.enterUser(user);   
	}
	@Given("I enter password {string}")
	public void iEnterPassword(String pas) {
		PageManager.getInstance().loginPage.enterPassword(pas);
	}
	@Then("I click login button")
	public void iClickLoginButton() {
		PageManager.getInstance().loginPage.clickLogin(); 
	}
}
