package GaneshSelenium;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.function.Function;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class WaitsConcept {

	WebDriver driver;

	/*
	 * wait to stop or hold a action for some time
	 * 
	 * types of waits
	 * 
	 * 1. Static wait -- hard wait Thread.sleep() -- Java -- time should be in milli
	 * seconds -- 1000 milli seconds = 1 second (Thread.sleep(10000))
	 * unconditionally stop the execution for the given time
	 * 
	 * 2. Dyanamic wait -- soft wait
	 * 
	 * A. Implicitly wait *
	 * 
	 * driver.manage().timeOuts().implicitlyWait(Duration.ofSeconds(20));
	 * driver.manage().timeOuts().implicitlyWait(Duration.ofMinutes(20));
	 * 
	 * Note mostly used for finding web element it is not specific , it is
	 * applicable for all the web element if its is declared in class level No need
	 * to write multiple times inside the method or class , only one time is enough
	 * default polling period is 500 milli seconds
	 * 
	 * B. Explicitly wait it will wait until the given condition is satisfied
	 * default polling period is 500 milli seconds it is not applicale for all,it is
	 * applicable only for the specific element
	 * 
	 * 2 Types
	 * 
	 * a. WebDriver wait *
	 * 
	 * 
	 * b. Fluent wait
	 * 
	 * we can determine our default polling time
	 * 
	 * we can handle exceptions also
	 * 
	 */

	@org.testng.annotations.Test
	private void threadSleep() throws InterruptedException {
		driver = new ChromeDriver();

		driver.get("https://www.facebook.com/");

		Thread.sleep(60000);

		driver.manage().window().maximize();
	}

	@org.testng.annotations.Test
	private void implicitWait() {
		driver = new ChromeDriver();

		driver.get("https://www.facebook.com/");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));

		driver.manage().window().maximize();

	}

	/*
	 * Desc :validation for wait param url param name author : ganesh
	 */

	private void webdriverWaitcon() {
		driver = new ChromeDriver();

		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();

		WebElement element = driver.findElement(By.id("email"));
		By name = By.id("email");

		/*
		 * WebDriver Wait
		 */

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		/*
		 * visiblity of
		 */
		WebElement until = wait.until(ExpectedConditions.visibilityOf(element));

		WebElement until2 = wait.until(ExpectedConditions.visibilityOfElementLocated(name));

		/*
		 * invisibilityOf
		 */
		wait.until(ExpectedConditions.invisibilityOf(element));
		wait.until(ExpectedConditions.invisibilityOfElementLocated(name));

		/*
		 * presence of element
		 */

		WebElement until3 = wait.until(ExpectedConditions.presenceOfElementLocated(name));

		/*
		 * stale element reference exception locator no longer attach with DOM
		 * 
		 * To hanle stale element reference eception 1.referesh -- catch block -- then
		 * driver.findelement -- element handle 2.using web driver wait -- pre defined
		 * method -- presssence of, visiblity 3.using web driver wait we can use
		 * predefined method as - staleness of 4.page object model
		 */
		WebElement until4 = wait.until(ExpectedConditions.visibilityOf(element));
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.stalenessOf(element)));

		/*
		 * element to be clickable
		 */
		WebElement until1 = wait.until(ExpectedConditions.elementToBeClickable(element));

		/*
		 * elementToBeSelected
		 */
		wait.until(ExpectedConditions.elementToBeSelected(element));

		until1.click();
		until1.clear();
		until1.sendKeys("ganesh");

	}

	private void fluentwaitConcept() {

		WebElement element = driver.findElement(By.xpath(""));

		// WebDriver wait

		// object creation

		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait1.until(ExpectedConditions.visibilityOf(element));

		// Fluent wait

		// object creation

		Wait<WebDriver> wait2 = new FluentWait<>(driver).withTimeout(Duration.ofSeconds(20))
				.pollingEvery(Duration.ofSeconds(2)).ignoring(Exception.class);

		WebElement until = wait2.until(new Function<WebDriver, WebElement>() {

			public WebElement apply(WebDriver driver) {

				return driver.findElement(By.xpath(""));
			}

		});
		until.click();

	}

	/*
	 * To take screenshot it is a interface
	 */

	@Test
	private void TakesScreenshotCon() throws IOException {

		/*
		 * search context webdriver -- parent webelement takesscreenshot -- child
		 * javascript executor
		 */

		WebDriver driver = new ChromeDriver();

		driver.get("https://greenstechnologys.com/index.html");

		// downcast to driver

		TakesScreenshot ts = (TakesScreenshot) driver;

		File src = ts.getScreenshotAs(OutputType.FILE);

		File dest = new File(
				"C:\\Users\\Lenovo\\eclipse-workspace\\Ganesh\\Cucumber_TestNg_Junit_Automation_Ganesh\\Screenshots\\shot.png");

		FileUtils.copyFile(src, dest);

	}

	@Test
	private void javascriptexe() throws InterruptedException {

//downcast to driver

		driver = new ChromeDriver();

		driver.get("https://snapdeal.com/");

		Thread.sleep(20000);

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		WebElement kitchen = driver.findElement(By.xpath("//span[contains(text(),'Home & Kitchen')]"));
		WebElement card = driver.findElement(By.xpath("//i[contains(@class,'clubIcon footerIconsImg')]"));

		Thread.sleep(20000);

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].scrollIntoView()", card);

		Thread.sleep(10000);

		js.executeScript("arguments[0].scrollIntoView()", kitchen);

	}

	@Test
	private void dateUsage() {

		/*
		 * create an object for Date
		 * 
		 */
		Date actualDateFormat = new Date();

		System.out.println("current date -->  " + actualDateFormat); // current date --> Sat Jun 15 07:10:24 IST 2024

		SimpleDateFormat simple = new SimpleDateFormat("dd/MM/yy HH:mm:ss");

		String newDateFormate = simple.format(actualDateFormat); // newDateFormate --> 15/06/24 07:10:24
		System.out.println("newDateFormate --> " + newDateFormate);

		String finalDate = newDateFormate.replaceAll("/", "").replaceAll(" ", "").replaceAll(":", "");
		System.out.println("finalDate --> " + finalDate);

		String name = "fileName" + finalDate + ".png";

		System.out.println(name);

	}

	@Test
	private void takeScreenshot1() throws IOException {

		Date d = new Date();
		SimpleDateFormat mat = new SimpleDateFormat("dd-MM-yy HH:mm:ss");

		String format = mat.format(d);
		String fileNumber = format.replaceAll("-", "").replaceAll(":", "").replaceAll(" ", "");
//		System.out.println("replaceAll " + order);

		WebDriver driver = new ChromeDriver();

		driver.get("https://greenstechnologys.com/courses.html");

		// downcast to driver

		TakesScreenshot ts = (TakesScreenshot) driver;

		File src = ts.getScreenshotAs(OutputType.FILE);

		File dest = new File(
				"C:\\Users\\Lenovo\\eclipse-workspace\\Ganesh\\Cucumber_TestNg_Junit_Automation_Ganesh\\Screenshots\\"
						+ fileNumber + "\\screen" + fileNumber + ".png");

		FileUtils.copyFile(src, dest);

	}

//	@Test
	private void realtime() {

		try {

			WebDriver driver = new ChromeDriver();
			driver.get("https://greenstechnologys.com/index.html");
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

			JavascriptExecutor jse = (JavascriptExecutor) driver;

			WebElement privacy = driver.findElement(By.xpath("//a[contains(text(),' Privacy Policy')]"));
			jse.executeScript("arguments[0].scrollIntoView()", privacy);

			privacy.click();

			TakesScreenshot ts = (TakesScreenshot) driver;
			File src = ts.getScreenshotAs(OutputType.FILE);

			Date date = new Date();

			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yy hh:mm:ss");

			String format = sdf.format(date);

			String ans = format.replaceAll("/", "").replaceAll(" ", "").replaceAll(":", "");

			File dest = new File(
					"C:\\Users\\Lenovo\\eclipse-workspace\\Ganesh\\Cucumber_TestNg_Junit_Automation_Ganesh\\Screenshots\\"
							+ ans + "\\greens" + ans + ".png");
			FileUtils.copyFile(src, dest);

		} catch (Exception e) {

			e.printStackTrace();

		}

	}

	private void takeScreenshot(WebDriver driver) throws IOException {
		Date d = new Date();
		SimpleDateFormat mat = new SimpleDateFormat("dd-MM-yy HH:mm:ss");
		String format = mat.format(d);
		String fileNumber = format.replaceAll("-", "").replaceAll(":", "").replaceAll(" ", "");

		// downcast to driver

		TakesScreenshot ts = (TakesScreenshot) driver;

		File src = ts.getScreenshotAs(OutputType.FILE);

		File dest = new File(
				"C:\\Users\\Lenovo\\eclipse-workspace\\Ganesh\\Cucumber_TestNg_Junit_Automation_Ganesh\\Screenshots\\"
						+ fileNumber + "\\screen" + fileNumber + ".png");

		FileUtils.copyFile(src, dest);

	}

	/*
	 * Scroll Down & Up Types
	 */

	@Test
	private void scrollingTypes() throws InterruptedException, IOException {

//		id, name, linkText, patialLinktext,xpath,className,  tagname, cssSelector

		/*
		 * Type 1 using WebElements
		 */

		WebDriver driver = new ChromeDriver();

		driver.get("https://snapdeal.com/");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement bottom = driver.findElement(By.xpath("//i[contains(@class,'neftbankIcon footerIconsImg')]"));

		WebElement top = driver.findElement(By.xpath("(//span[contains(@class,'catText')])[1]"));

		WebElement helpCentre = driver.findElement(By.xpath("//a[text()='Help Center']"));

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].scrollIntoView();", bottom,top);

		Thread.sleep(10000);
		
		js.executeScript("arguments[1].scrollIntoView();", bottom,top);

		/*
		 * scrolling using Actions class
		 */

		Actions act = new Actions(driver);
		
		act.scrollToElement(bottom).perform();

		/*
		 * Type 2 using Axis (X,Y) without Element
		 */

		js.executeScript("window.scrollBy(0,2000)");
		
		takeScreenshot(driver);
		
		Thread.sleep(10000);
		
		js.executeScript("window.scrollBy(0,-2000)");
		
		js.executeScript("arguments[1].scrollIntoView()", bottom,helpCentre);
				
		takeScreenshot(driver);
		
		
		/*
		 * Type 2 a
		 * To find height of application return document.body.scrollHeight return
		 * document.documentElement.scrollHeight
		 */
		
		long totalHeight = (long) js.executeScript("return document.body.scrollHeight");
		System.out.println("length " + totalHeight); //2300
		
		js.executeScript("window.scrollBy(0,2000)");
		

		/*
		 * Type 3  scrolling maximum height
		 */

		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");

		Thread.sleep(10000);

		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
	}
	
	@Test
	private void otherJavaScriptActions() {

		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		WebElement check = driver.findElement(By.xpath("//label[text()='Very bad']//preceding-sibling::input[contains(@id,'pollanswers-4')]"));
//		check.click();
		
		/*
		 * click
		 */
		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("arguments[0].click();", check);
		
		
		WebElement news = driver.findElement(By.xpath("//input[contains(@id,'newsletter-email')]"));
		
//		news.sendKeys("hello");
		
		/*
		 * sendKeys
		 */
		
		js.executeScript("arguments[0].setAttribute('value','hello');", news);
		
		
		String attribute = news.getAttribute("name");
		System.out.println("web element attribute "+attribute);
	
		
		/*
		 * getAttribute
		 */
		
		String executeScript = js.executeScript("return arguments[0].getAttribute('name');", news).toString();
		System.out.println("executeScript attribute "+executeScript);
	
	}
	
	@Test
	private void highLightBorder() {
WebDriver driver = new ChromeDriver();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		js.executeScript("location.reload()");
		
		WebElement news = driver.findElement(By.xpath("//input[contains(@id,'newsletter-email')]"));
		
		js.executeScript("arguments[0].setAttribute('value','hello')", news);
		
		js.executeScript("arguments[0].setAttribute('style','border:5px solid red;background:green');", news);
			
	}

	@Test
	private void findHeight() throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.get("https://snapdeal.com/");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

//		WebElement bottom = driver.findElement(By.xpath("//i[contains(@class,'neftbankIcon footerIconsImg')]"));
//		
//		WebElement top = driver.findElement(By.xpath("(//span[contains(@class,'catText')])[1]"));

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");

		Thread.sleep(10000);

		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");

		/*
		 * To find height of application return document.body.scrollHeight return
		 * document.documentElement.scrollHeight
		 */

		long totalHeight = (long) js.executeScript("return document.body.scrollHeight");
		System.out.println("length " + totalHeight);

		driver.quit();

	}
	
	@Test
	private void functionsJavaScriptExecutor() {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		WebElement good = driver.findElement(By.xpath("//input[contains(@id,'pollanswers-2')]"));
		
		/*
		 * click()
		 */
		
//		js.executeScript("arguments[0].click()",good );
		
		js.executeScript("document.body.getElementById('pollanswers-2').click();");
		
		/*
		 * sendkeys()
		 */
		
		js.executeScript("arguments[0].setAttribute('value', 'new value for element')",good );

		/*
		 *  getattribute()
		 */
		
		js.executeScript("return arguments[0].getAttribute('value')",good );
	}

}
