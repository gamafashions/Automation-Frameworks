package TEST;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Selenium_Actions {
WebDriver driver;	

@Test
public void method() {
	driver = new ChromeDriver();
	driver.get("https://www.snapdeal.com/");
    WebElement menFashion = driver.findElement(By.xpath("//span[text()=\"Men's Fashion\"]"));
	Actions act = new Actions(driver);
	act.moveToElement(menFashion).perform();
//	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//    wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//button[@id='pushAllow']")));
//	driver.findElement(By.xpath("(//span[text()='Sunglasses'])[1]")).click();
//	driver.findElement(By.xpath("//p[text()='Peter Jones - White Square Sunglasses ( Pack of 1 )']")).click();
//	driver.findElement(By.xpath("//span[text()='add to cart']")).click();
	
}

}
/*
 NSE:
 Nifty fifty: //table[@id='equityStockTable']/tbody/tr/td[text()='NIFTY 50']/following-sibling::td[9]
 Nifty 50 img: (//div[@class='form-inline niftyFifty'])[1]/div/figure/a/img
 MakeMyTrip - Indigo: //div/div/p[text()='Popular Filters']/../div/div/label/div/p[text()=' IndiGo   ']
 Practo: //h2[text()='Dr. M. Phani Babu']/../../../../following-sibling::div/div/div/div/div/button[text()='Book Clinic Visit']
 
 */
















