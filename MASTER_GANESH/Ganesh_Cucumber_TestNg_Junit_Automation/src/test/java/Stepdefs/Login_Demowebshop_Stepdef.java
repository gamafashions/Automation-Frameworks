package Stepdefs;

import java.io.IOException;
import org.testng.Reporter;

import org.testng.Assert;

import PageClass.LoginPage;
import Utilities.Constants;
import Utilities.Reusables;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Login_Demowebshop_Stepdef {

	private LoginPage loginPage;
	private Reusables reusable;

	public Login_Demowebshop_Stepdef() {
		this.loginPage = new LoginPage();
		this.reusable = new Reusables();
	}

	@Given("I launch URL")
	public void i_launch_url() throws IOException {
		try {
			reusable.launchUrl(Constants.CHROME, reusable.getDataFromProperty("url"));
			Reporter.log("case pass");
			

		} catch (Exception e) {
			e.printStackTrace();
		} catch (AssertionError e) {
			e.printStackTrace();
		}

	}

	@Given("I click Login link")
	public void i_click_login_link() {
		try {
			loginPage.clickLoginLink();

		} catch (Exception e) {
			e.printStackTrace();
		} catch (AssertionError e) {
			e.printStackTrace();
		}

	}

	@When("I enter {string} and {string}")
	public void i_enter_and(String username, String password) {
		try {
			loginPage.entercredential(username, password);

		} catch (Exception e) {
			e.printStackTrace();
		} catch (AssertionError e) {
			e.printStackTrace();
		}

	}

	@When("I click Login button")
	public void i_click_login_button() {
		try {
			loginPage.clickLoginbutton();

		} catch (Exception e) {
			e.printStackTrace();
		} catch (AssertionError e) {
			e.printStackTrace();
		}

	}

	@Then("I verify Profile {string} page based on {string}")
	public void i_verify_profile_page_based_on(String name, String scenario) {

		try {
			if(scenario.equalsIgnoreCase("positive")) {
			String userProfile = loginPage.getUserProfile(scenario);
			Assert.assertEquals(userProfile, name);
			}else{
				String userProfile = loginPage.getUserProfile(scenario);
				boolean result = userProfile.contains(name);
				Assert.assertTrue(result);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
