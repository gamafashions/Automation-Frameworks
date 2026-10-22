package POM;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public interface Login_Xpaths {
	
	String loginLink ="//a[@class='ico-login']";
	String email = "Email";
	String password ="Password";
	String loginButton = "//input[@value='Log in']";
	String userProfile ="//div[@class='header-links']//a[@href='/customer/info']";
	String errormessage = "//div[@class='validation-summary-errors']";
	
 
}
