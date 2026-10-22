package com.fb;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class BrowserLaunch {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\admin\\MASTER_GANESH\\Ganesh_SeleniumSetProperty\\Driver\\chromedriver.exe");

		WebDriver d = new ChromeDriver();
		d.get("https://www.facebook.com/");

	}
}
