package GaneshSelenium;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Selenium {
	WebDriver driver;

	@Test
	private void method() throws AWTException {

		/*
		 * Actions Class
		 */

		/*
		 * in sprint automation
		 */

		driver = new ChromeDriver();

//		driver.get("https://demo.automationtesting.in/Static.html");

		driver.get("https://www.facebook.com/");
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();

//		WebElement src = driver.findElement(By.xpath("//img[contains(@id,'angular')]"));
//		WebElement tgt = driver.findElement(By.xpath("//div[contains(@id,'droparea')]"));

		Actions act = new Actions(driver);

		/*
		 * click and hold
		 */

//		act.clickAndHold(src);

		/*
		 * drag and drop
		 */

//		act.dragAndDrop(src, tgt).perform();

		/*
		 * keyDown and KeyUp
		 */

//		WebElement username = driver.findElement(By.id("email"));
//		act.keyDown(Keys.SHIFT).perform();
//		username.sendKeys("ganesh");
//		act.keyUp(Keys.SHIFT).perform();

		Robot robo = new Robot();

		WebElement username1 = driver.findElement(By.id("email"));
		robo.keyPress(KeyEvent.VK_SHIFT);
		username1.sendKeys("kumar");

	}

}
