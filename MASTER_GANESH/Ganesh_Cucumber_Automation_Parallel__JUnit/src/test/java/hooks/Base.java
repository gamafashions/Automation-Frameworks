package hooks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Base {
	
	public static ThreadLocal<WebDriver> local= new ThreadLocal<WebDriver>();
	public  void m1() {
		local.set(new ChromeDriver());
		 

	}

}
