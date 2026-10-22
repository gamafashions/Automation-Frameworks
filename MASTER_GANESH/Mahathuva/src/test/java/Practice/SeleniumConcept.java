package Practice;

import java.io.File;
import java.time.Duration;
import java.util.List;
import java.util.function.Function;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.Functions;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class SeleniumConcept {
	WebDriver driver;
	@Test
	public void flipKart() {
	try {
	driver= new ChromeDriver();
	driver.get("https://www.flipkart.com/");;
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.manage().window().maximize();
driver.findElement(By.xpath("//input[@title='Search for Products, Brands and More']")).sendKeys("iPhone");
driver.findElement(By.xpath("//input[@title='Search for Products, Brands and More']/preceding::*[local-name()='svg']")).click();
WebElement iPhone = driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (Teal, 256 GB)']"));
	System.out.println("iPhone Name : "+iPhone.getText()); //Apple iPhone 16 (Teal, 256 GB)
	}
	catch(Exception e) {
	e.printStackTrace();
	}
	}
	
@Test	
public void amazon() {
try {
ChromeOptions opt = new ChromeOptions();
opt.addArguments("--headless");
driver= new ChromeDriver(opt);
//driver.manage().deleteAllCookies();
//driver.navigate().refresh();
driver.get("https://www.amazon.in/");
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
driver.manage().window().maximize();

//Thread.sleep(1000);
driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("iPhone 16 pro max");	
//			phone.sendKeys("iPhone");
//			phone.click();
driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
WebElement phone = driver.findElement(By.xpath("//span[text()='iPhone 16 Pro Max 256 GB: 5G Mobile Phone with Camera Control, 4K 120 fps Dolby Vision and a Huge Leap in Battery Life. Works with AirPods; White Titanium']"));
System.out.println("Phone Name : "+phone.getText());
WebElement price = driver.findElement(By.xpath("//div/a/h2/span[text()='iPhone 16 Pro Max 256 GB: 5G Mobile Phone with Camera Control, 4K 120 fps Dolby Vision and a Huge Leap in Battery Life. Works with AirPods; White Titanium']/../../../following-sibling::div/following-sibling::div/div/div/div/div/div/a/span/span[text()='₹1,35,900']"));
//WebElement price = driver.findElement(By.xpath("//div[@data-asin='B0DGJ3L6LR']/div/div/span/div/div/div/div/div/div/div/div/div/div//span[text()='₹1,35,900']"));
System.out.println("Price : "+price.getText());	
System.out.println("Inner Text : "+price.getAttribute("innerText"));
JavascriptExecutor js = (JavascriptExecutor)driver;
String text =(String) js.executeScript("return arguments[0].innerText;",price);
System.out.println("JS Price : "+text);

			}
		
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	@Test
	public void webTable() {
	try {
		driver=new ChromeDriver();
		driver.get("https://www.techlistic.com/2017/02/automate-demo-web-table-with-selenium.html");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		WebElement city = driver.findElement(By.xpath("//table[@class='tsc_table_s13']/tbody/tr/th/following-sibling::td//span[text()='4']/../preceding-sibling::td[3]"));
		System.out.println("City : "+city.getText());
			
	}
	catch(Exception e) {
	e.printStackTrace();
	}
	}
	
@Test	
public void ipl20() {
try {
//ChromeOptions opt = new ChromeOptions();
//opt.addArguments("--headless");
driver = new ChromeDriver();
driver.get("https://www.iplt20.com/");
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
driver.findElement(By.xpath("//div[@class='site-navbar-wrap']/div/div/nav/child::ul/li[2]/a")).click();
WebElement nrr = driver.findElement(By.xpath("//div[@ng-if='pointsTableData.length > 0']/div/div/div/table/tbody/following-sibling::tbody/tr/td/div/h2[text()='GT']/../../following-sibling::td[5]"));
System.out.println("NRR Points : "+nrr.getText());	
}
catch(Exception e) {
e.printStackTrace();
};
}

@Test
public void cosmocode() {
	try {
driver=new ChromeDriver();
driver.get("https://cosmocode.io/automation-practice-webtable/");
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//WebElement checkbox = driver.findElement(By.xpath("//table[@id='countries']/tbody/tr/following-sibling::tr/td[4][text()='Afghani']/preceding-sibling::td[3]"));
//WebElement until = wait.until(ExpectedConditions.visibilityOf(checkbox));
//until.click();
WebElement element = driver.findElement(By.xpath("//table[@id='countries']/tbody/tr/td[4][text()='Dram']/preceding-sibling::td[3]"));
Thread.sleep(20000);
element.click();
}
	catch(Exception e) {
		e.printStackTrace();
	}
}

@Test
public void practo() {
try {
driver=new ChromeDriver();
driver.get("https://www.practo.com/");
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));	
driver.findElement(By.xpath("//input[@placeholder='Search doctors, clinics, hospitals, etc.']/../following-sibling::div/child::div//span/div[text()='Dentist']")).click();
//driver.findElement(By.xpath("//h2[text()='Dr. Bhavin Shah']/../../../../following-sibling::div/child::div/div/div/div/button[text()='Book Clinic Visit']")).click();
}
catch(Exception e) {
e.printStackTrace();	
}
}

@Test
public void googlePopulate() {
try {
driver=new ChromeDriver();
driver.get("https://www.google.com/");
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
driver.findElement(By.xpath("//textarea[@title='Search']")).sendKeys("Java");
List<WebElement> elements = driver.findElements(By.xpath("//textarea[@aria-label='Search']/../../../following-sibling::div/child::div/div/div/div/ul[@role='listbox']"));
for(WebElement element : elements) {
	System.out.println(element.getText());
//	String name = element.getAttribute("InnerText"); why this is not pick the element name?
//	System.out.println(name);
}
		
}
catch(Exception e) {
e.printStackTrace();
}
}

@Test
public void irctc() {
try {
driver=new ChromeDriver();
driver.get("https://www.irctc.co.in/nget/train-search");
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
driver.findElement(By.xpath("//input[@role='searchbox']")).sendKeys("Chennai");
driver.findElement(By.xpath(""));
driver.findElement(By.xpath(""));
}
catch(Exception e) {
e.printStackTrace();	
}
}

public void waitMethods() {
try {
	driver = new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	WebElement element = driver.findElement(By.xpath(""));
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	wait.until(ExpectedConditions.elementToBeClickable(element));
	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("")));
	wait.until(ExpectedConditions.elementToBeSelected(By.xpath("")));
	wait.until(ExpectedConditions.elementToBeSelected(element));
	wait.until(ExpectedConditions.visibilityOf(element));
	wait.until(ExpectedConditions.invisibilityOf(element));
	wait.until(ExpectedConditions.alertIsPresent());
	wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(1));
	
	WebElement ele = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("")));
	wait.until(ExpectedConditions.refreshed(ExpectedConditions.stalenessOf(ele)));
	ele.click();
	
	
	Wait<WebDriver> waits = new FluentWait<>(driver)
	.withTimeout(Duration.ofSeconds(20))
	.pollingEvery(Duration.ofSeconds(20))
	.ignoring(Exception.class);
	
	waits.until(new Function<WebDriver, WebElement>() {
		public WebElement apply(WebDriver driver) {
			return driver.findElement(By.xpath(""));
		}
	}
			);
	
}
catch(StaleElementReferenceException e1) {
	WebElement element = driver.findElement(By.xpath(""));
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	WebElement ele = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("")));
	wait.until(ExpectedConditions.refreshed(ExpectedConditions.stalenessOf(ele)));
	ele.click();
	}
catch(Exception e) {
e.printStackTrace();
}
}

@Test
public void webTableConcept() {
try {
driver=new ChromeDriver();
driver.get("https://cosmocode.io/automation-practice-webtable/");
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));	
WebElement language = driver.findElement(By.xpath("//table/tbody/tr/td/strong[text()='Andorra']/../following-sibling::td[3]"));
System.out.println("Language based on Country : "+language.getText());
WebElement currency=driver.findElement(By.xpath("//table/tbody/tr/td[text()='Dari Persian; Pashto']/preceding-sibling::td[1]"));
System.out.println("Currency based on Language : "+currency.getText());
List<WebElement>capitals = driver.findElements(By.xpath("//table/tbody/tr/td[text()='Euro']/preceding-sibling::td[1]"));
for(WebElement capital:capitals) {
System.out.println("Capitals based on Currency : "+capital.getText());	
}
//List<WebElement> checkbx=driver.findElements(By.xpath("//table/tbody/tr/td[text()='Euro']/preceding-sibling::td[3]/input[@type='checkbox']"));
//for(WebElement box:checkbx) {
//	box.click();
//}
driver.findElement(By.xpath("//table/tbody/tr/td[text()='Brussels']/preceding-sibling::td[2]/input[@type='checkbox']")).click();

}
catch(Exception e) {
e.printStackTrace();	
}
}
	








//internel error vandha adha epdi handle pannuva? 500
//method epdi validate pannuva














}
