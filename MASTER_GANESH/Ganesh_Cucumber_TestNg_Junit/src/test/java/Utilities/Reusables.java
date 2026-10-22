package Utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Reusables {

	public static WebDriver driver;

	public void launchUrl(Constants browser, String url) {
		switch (browser) {
		case CHROME:
			driver = new ChromeDriver();
			driver.get(url);
			break;
		case EDGE:
			driver = new EdgeDriver();
			driver.get(url);
			break;
		case FIREFOX:
			driver = new FirefoxDriver();
			driver.get(url);
			break;
		default:
			throw new WebDriverException();

		}
	}

	public String getDataFromProperty(String key) throws IOException {

		Properties prop = new Properties();
		File file = new File(System.getProperty("user.dir") + "\\Credentials.properties");
		FileInputStream stream = new FileInputStream(file);
		prop.load(stream);
		String value = prop.get(key).toString();
		return value;
	}

	public void click(String name,String clickXpath) {
		
		switch(name.toUpperCase()){
		case "ID":
			driver.findElement(By.id(clickXpath)).click();
			break;
        case "NAME":
        	driver.findElement(By.name(clickXpath)).click();
			break;
         case "XPATH":
        	 driver.findElement(By.xpath(clickXpath)).click();
            break;
         case "LINKTEXT":
        	 driver.findElement(By.linkText(clickXpath)).click();
            break;

		default:
			throw new NoSuchElementException("Xpath wrong");
	}
	

	}

	public void sendKeys(String name ,String locator,String text) {
		switch(name.toUpperCase()){
			case "ID":
				driver.findElement(By.id(locator)).sendKeys(text);
				break;
            case "NAME":
            	driver.findElement(By.name(locator)).sendKeys(text);
				break;
             case "XPATH":
            	 driver.findElement(By.xpath(locator)).sendKeys(text);
	            break;

			default:
				throw new NoSuchElementException("Xpath wrong");
		}
		

	}


	public String getAttribute(String name,String locator) {
		String attribute = null;
		switch(name.toUpperCase()){
		case "ID":
			 attribute = driver.findElement(By.id(locator)).getAttribute("value");
			
			break;
        case "NAME":
        	 attribute = driver.findElement(By.name(locator)).getAttribute("value");
			
			break;
         case "XPATH":
        	  attribute = driver.findElement(By.xpath(locator)).getAttribute("value");
 		
            break;

		default:
			throw new NoSuchElementException("Xpath wrong");
	}
	
		return attribute;

	}

	public String getText(String name,String locator) {
		String text = null;
		switch(name.toUpperCase()){
		case "ID":
			 text = driver.findElement(By.id(locator)).getText();
			
			break;
        case "NAME":
        	text = driver.findElement(By.name(locator)).getText();
			
			break;
         case "XPATH":
        	 text = driver.findElement(By.xpath(locator)).getText();
 		
            break;

		default:
			throw new NoSuchElementException("Xpath wrong");
	}
	
		return text;
	}
	
	public void staleRefresh(WebElement element) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.stalenessOf(element)));
		
	}
	
	public void stalePresence(By locator) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		
	}
	
	public void staleVisible(WebElement element) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));	
		wait.until(ExpectedConditions.visibilityOf(element));
		
	}
	
	
	
	
}
