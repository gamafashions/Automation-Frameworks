package Utilities;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class DriverManager {
	private static ThreadLocal<WebDriver> threadLocalDriver = new ThreadLocal<>();

	public static void initDriver(String browser) {
		if (threadLocalDriver.get() == null) {
			switch (browser.toLowerCase()) {
			case "chrome":
				threadLocalDriver.set(new ChromeDriver());
				break;
			case "firefox":
				threadLocalDriver.set(new FirefoxDriver());
				break;
			case "edge":
				threadLocalDriver.set(new EdgeDriver());
				break;
			case "safari":
				threadLocalDriver.set(new SafariDriver());
				break;
			default:
				throw new IllegalArgumentException("Unsupported browser: " + browser);
			}
			WebDriver driver = threadLocalDriver.get();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		}
	}

	public static WebDriver getDriver() {
		if (threadLocalDriver.get() == null) {
			throw new IllegalStateException("Driver is not initialized. Call initializeDriver() first.");
		}
		return threadLocalDriver.get();
	}

	public static void quitDriver() throws InterruptedException {
		WebDriver driver = threadLocalDriver.get();
		if (driver == null) { 
			try {
				Thread.sleep(5000);
				driver.quit(); 
			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				threadLocalDriver.remove(); // Always clear the ThreadLocal reference
			}
		}
	}

}
