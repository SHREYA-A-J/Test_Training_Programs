package tests;

import org.testng.annotations.Test;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
 

public class NavigationCommands {

	@Test
	
	public void doTestNavigationCommands() {
		
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.navigate().to("https://www.selenium.dev/selenium/web/web-form.html");
	
	driver.findElement(By.linkText("Return to index")).click();
		
	}
}
