package Utilities;

import java.io.File;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestUtilities extends DriverManager {
	
	public static void launchUrl(String url) {
		DriverManager.getDriver().get(url);
	}

	public WebElement getElement(String locatorType, String locatorValue) {
		WebDriver driver = DriverManager.getDriver();
		switch (locatorType.toLowerCase()) {
		case "id":
			return driver.findElement(By.id(locatorValue));
		case "name":
			return driver.findElement(By.name(locatorValue));
		case "xpath":
			return driver.findElement(By.xpath(locatorValue));
		case "css":
			return driver.findElement(By.cssSelector(locatorValue));
		case "class":
			return driver.findElement(By.className(locatorValue));
		case "tag":
			return driver.findElement(By.tagName(locatorValue));
		case "linktext":
			return driver.findElement(By.linkText(locatorValue));
		case "partiallinktext":
			return driver.findElement(By.partialLinkText(locatorValue));
		default:
			throw new IllegalArgumentException("Invalid locator type: " + locatorType);
		}
	}
}
