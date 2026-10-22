package Practice;

import java.io.File;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class GoogleSearchBox {
	WebDriver driver;
	
@Test
public void populate1() {
try {
ChromeOptions opt = new ChromeOptions();
opt.addArguments("--incognito");
driver= new ChromeDriver(opt);
driver.get("https://www.google.com/");
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
driver.findElement(By.xpath("//textarea[@title='Search']")).sendKeys("Java");
List<WebElement> elements=	driver.findElements(By.xpath("//textarea[@title='Search']/../../../following-sibling::div/child::div/following-sibling::div/div/div/div/ul/li"));
for(WebElement element:elements) {
if(element.getText().equalsIgnoreCase("Java Online Compiler")) {
System.out.println(element.getText());
break;
}
else {
System.out.println(element.getText());
}
}
}
catch(Exception e) {
e.printStackTrace();	
}
}

@Test
public void populate2() {
try {
driver= new ChromeDriver();
driver.get("https://www.google.com/");
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));	
driver.findElement(By.xpath("//textarea[@title='Search']")).sendKeys("Flight");
List<WebElement> elements = driver.findElements(By.xpath("//textarea[@title='Search']/../../../following-sibling::div/child::div/div/div/div/ul"));
for(WebElement element:elements) {
System.out.println(element.getText());
}
}
catch(Exception e) {
e.printStackTrace();
}
}

@Test
public void practo() {
try {
ChromeOptions opt = new ChromeOptions();
opt.addArguments("--incognito");
driver= new ChromeDriver(opt);
driver.get("https://www.practo.com/");
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));	
driver.findElement(By.xpath("//input[@placeholder='Search doctors, clinics, hospitals, etc.']")).sendKeys("Dentist");
Thread.sleep(20000);
driver.findElement(By.xpath("//input[@placeholder='Search doctors, clinics, hospitals, etc.']/../following-sibling::div/child::div/child::div/child::div/following-sibling::span/child::div[text()='Dentist']")).click();
//Pagination?
Thread.sleep(30000);
driver.findElement(By.xpath("//h2[text()='Dr. P.Uma Devi']/../../../../following-sibling::div/div/div/div/div/button[text()='Book Clinic Visit']")).click();
Thread.sleep(20000);
//driver.findElement(By.xpath("//div[text()='Sun, 18 May']")).click();
driver.findElement(By.xpath("(//div[@class='c-slots-header pure-g'])[1]/following-sibling::div/div/div/following-sibling::div/div/span[text()='05:30 PM']")).click();;
TakesScreenshot ts = (TakesScreenshot)driver;
File src = ts.getScreenshotAs(OutputType.FILE);
File dest = new File(System.getProperty("user.dir")+"\\target"+"appointment.png");
FileUtils.copyFile(src,dest);
}
catch(Exception e) {
e.printStackTrace();
}
}


@Test
public void amazon() {
try {
driver= new ChromeDriver();
driver.get("https://www.amazon.in/");
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("wallmount");
driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
// i could not fetch the exact link without using index 
//driver.findElement(By.xpath("(//span[text()='Robustt TV Wall Mount 26 to 63 Inches - Pack of 1 | Heavy Duty TV Wall Stand | Flat Panel TV Wall Mount | Universal Fixed Stand'])[2]")).click();
driver.findElement(By.xpath("//div[@id='02ee6c58-67ad-4fda-be2a-bedf30eadc1f']/div/div/span/div/div/div/child::div/following-sibling::div/div/div/div/a/h2[@aria-label='Robustt TV Wall Mount 26 to 63 Inches - Pack of 1 | Heavy Duty TV Wall Stand | Flat Panel TV Wall Mount | Universal Fixed Stand']")).click();
}
catch(Exception e) {
e.printStackTrace();	
}
}

@Test
public void alertPractice() {
try {
driver= new ChromeDriver();
driver.get("https://the-internet.herokuapp.com/javascript_alerts");
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
Alert alert = driver.switchTo().alert();
alert.accept();
Thread.sleep(3000);
driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();
alert.dismiss();
Thread.sleep(3000);
driver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();
String text = alert.getText();
alert.sendKeys(text);
Thread.sleep(3000);
alert.accept();
}
catch(Exception e) {
e.printStackTrace();	
}
}

@Test
public void windowsHandlingPractice() {
try {
driver= new ChromeDriver();
driver.get("https://www.pwc.in/");
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));	
String parent = driver.getWindowHandle();
driver.findElement(By.xpath("//a[@title='SocialFollow_Youtube']")).click();
Set<String> handles = driver.getWindowHandles();
for(String handle:handles) {
if(!parent.equals(handle)) {
	driver.switchTo().window(handle);
	System.out.println(driver.getTitle());
}
}
}
catch(Exception e) {
e.printStackTrace();	
}
}

@Test
public void pwcForMultipleWindowsHandling() {
try {
driver= new ChromeDriver();
driver.get("https://www.pwc.in/");
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
driver.findElement(By.xpath("//a[@title='Facebook Follow']")).click();
driver.findElement(By.xpath("//a[@title='Linkedin Follow']")).click();
driver.findElement(By.xpath("//a[@title='X Follow']")).click();
driver.findElement(By.xpath("//a[@title='SocialFollow_Youtube']")).click();
driver.findElement(By.xpath("//a[@title='Instagram Follow']")).click();
String parent = driver.getWindowHandle();
Set<String> windows = driver.getWindowHandles();
System.out.println("Total Size Count : "+windows.size());
for(String window:windows) {
	driver.switchTo().window(window);
	String text = driver.getTitle();
	System.out.println(text);
if(text.contains("LinkedIn") || (text.contains("Instagram"))) {
	driver.switchTo().window(window);
		System.out.println("Final Window : "+driver.getTitle());
		driver.close();
	}
}

}
catch(Exception e) {
e.printStackTrace();	
}
}

}
