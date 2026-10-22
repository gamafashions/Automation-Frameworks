package Practice;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class BrokenLink {
WebDriver driver = new ChromeDriver();	
@Test	
public void findBrokenLink() throws IOException {
driver.get("https://practice-automation.com/broken-links/");
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
List<WebElement> links = driver.findElements(By.tagName("a"));
for(WebElement link:links) {
String url =link.getAttribute("href");
if(url==null || url.isEmpty()) {
continue;	
}
if(isBrokenLink(url)) {
System.out.println("Broken Links : " +url);	
}
}
}
//@Test
public  boolean isBrokenLink(String linkUrl) throws IOException {
URL url = new URL(linkUrl);	
HttpURLConnection http = (HttpURLConnection)url.openConnection();
http.setRequestMethod("HEAD");
http.connect();
int res = http.getResponseCode();
if(res>=400) {
return true;	
}
return false;
}
}
