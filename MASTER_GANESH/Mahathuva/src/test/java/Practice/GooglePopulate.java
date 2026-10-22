package Practice;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class GooglePopulate {
@Test
public void googlePopulateMethod() {
WebDriver driver = new ChromeDriver();
driver.get("https://www.google.com/");
//driver.manage().deleteAllCookies();
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
driver.findElement(By.xpath("//textarea[@title='Search']")).sendKeys("mobile");
List<WebElement> texts = driver.findElements(By.xpath("//textarea[@title='Search']/../../../following-sibling::div/child::div[@jsname='aajZCb']"));
System.out.println("Search Keyword Results are below: ");
System.out.println("---------------------------------");
for(WebElement text:texts) {
	String keywords = text.getText();
	System.out.println(keywords);
	System.out.println("***************************************");
}
}
}
