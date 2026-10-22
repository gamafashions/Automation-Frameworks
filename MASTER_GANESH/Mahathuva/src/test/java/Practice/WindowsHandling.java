package Practice;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class WindowsHandling {
WebDriver driver;	

@Test
public void fromParentToChild() {
driver = new ChromeDriver();
driver.get("https://www.pwc.in/");
driver.findElement(By.xpath("//a[@title='Facebook Follow']")).click();
String parent = driver.getWindowHandle();
Set<String> windows = driver.getWindowHandles();
for(String window:windows) {
	if(!window.equals(parent)) {
		driver.switchTo().window(window);
		System.out.println("Parent to Child : "+driver.getTitle());
	}
}
}

@Test
public void fromChildToParent() {
	driver = new ChromeDriver();
	driver.get("https://www.pwc.in/");
	driver.findElement(By.xpath("//a[@title='Facebook Follow']")).click();
	String parent = driver.getWindowHandle();
	Set<String> windows =driver.getWindowHandles();
	for(String w:windows) {
		if(w.equals(parent)) {
			driver.switchTo().window(parent);
			System.out.println("Child to Parent : "+driver.getTitle());
		}
	}
}

@Test
public void fromChildToParentDirectWay() {
	driver = new ChromeDriver();
	driver.get("https://www.pwc.in/");
	driver.findElement(By.xpath("//a[@title='Facebook Follow']")).click();
	String parent = driver.getWindowHandle();
	driver.switchTo().window(parent);
	System.out.println("Child to Parent : "+driver.getTitle());
}

@Test
public void switchToUsingTitle() {
	driver = new ChromeDriver();
	driver.get("https://www.pwc.in/");
	driver.findElement(By.xpath("//a[@title='Facebook Follow']")).click();
	driver.findElement(By.xpath("//a[@title='X Follow']")).click();
	driver.findElement(By.xpath("//a[@title='Linkedin Follow']")).click();
	driver.findElement(By.xpath("//a[@title='SocialFollow_Youtube']")).click();
	driver.findElement(By.xpath("//a[@title='Instagram Follow']")).click();
	String parent = driver.getWindowHandle();
	Set<String> windows = driver.getWindowHandles();
	for(String w:windows) {
		driver.switchTo().window(w);
		String title = driver.getTitle();
		System.out.println("Titles : "+title);
		if(title.contains("Facebook")||(title.contains("YouTube"))) {
			System.out.println("Current Window : "+driver.getTitle());
			driver.close();
		}
	}
	
}

@Test
public void switchToByIndex() {
	driver = new ChromeDriver();
	driver.get("https://www.pwc.in/");
	driver.findElement(By.xpath("//a[@title='Facebook Follow']")).click();
	driver.findElement(By.xpath("//a[@title='X Follow']")).click();
	driver.findElement(By.xpath("//a[@title='Linkedin Follow']")).click();
	driver.findElement(By.xpath("//a[@title='SocialFollow_Youtube']")).click();
	driver.findElement(By.xpath("//a[@title='Instagram Follow']")).click();
	String parent = driver.getWindowHandle();
	Set<String> windows = driver.getWindowHandles();
	List<String> wins = new ArrayList<>();
	wins.addAll(windows);
	driver.switchTo().window(wins.get(2));
	System.out.println(driver.getTitle());
	driver.close();
	
}
}









