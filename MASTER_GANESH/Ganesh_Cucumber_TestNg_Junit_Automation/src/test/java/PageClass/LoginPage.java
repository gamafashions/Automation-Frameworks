package PageClass;

import java.util.NoSuchElementException;

import POM.Login_Xpaths;
import Utilities.Reusables;

public class LoginPage {

	private Login_Xpaths loginXpath;
	private Reusables reusables;

	public LoginPage() {

		this.reusables = new Reusables();
	}

	public void clickLoginLink() {

		reusables.click("xpath", Login_Xpaths.loginLink);

	}
	
	public void entercredential(String email,String pass) {

		reusables.sendKeys("id", Login_Xpaths.email, email);
		reusables.sendKeys("id", Login_Xpaths.password, pass);
	}
	
	public void clickLoginbutton() {

		reusables.click("xpath", Login_Xpaths.loginButton);
	}
	
	
	public String getUserProfile(String scenario ) {
		String text = null;
		switch (scenario.toUpperCase()) {
		case "POSITIVE":
			text = reusables.getText("xpath", Login_Xpaths.userProfile);
			break;
		case "NEGATIVE":
			text = reusables.getText("xpath", Login_Xpaths.errormessage);
			break;
		default:
			throw new NoSuchElementException();

		}
		return text;	
	}
			
}

