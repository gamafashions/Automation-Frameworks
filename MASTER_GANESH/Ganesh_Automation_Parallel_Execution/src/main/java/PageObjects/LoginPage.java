package PageObjects;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Utilities.DriverManager;
import Utilities.TestUtilities;

public class LoginPage extends TestUtilities {

    // Constructor
    public LoginPage() {
        PageFactory.initElements(DriverManager.getDriver(), this);
    }

    // Locators
    @FindBy(id = "email")
    private WebElement userName;

    @FindBy(id = "pass")
    private WebElement password;

    @FindBy(name = "login")
    private WebElement loginButton;

    // Private methods for internal usage
    private void waitForVisibility(WebElement element) {
        new WebDriverWait(getDriver(), Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOf(element));
    }

    private void waitForClickability(WebElement element) {
        new WebDriverWait(getDriver(), Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(element));
    }

    // Action methods
    public void enterUser(String text) {
        waitForVisibility(userName);
        userName.clear();
        userName.sendKeys(text);
    }

    public void enterPassword(String text) {
        waitForVisibility(password);
        password.clear();
        password.sendKeys(text);
    }

    public void clickLogin() {
        waitForClickability(loginButton);
        loginButton.click();
    }

}
