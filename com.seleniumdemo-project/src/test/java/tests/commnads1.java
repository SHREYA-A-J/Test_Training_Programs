package tests;
 
 
 
import org.openqa.selenium.By;
 
//import java.time.Duration;
 
//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
 
import org.testng.annotations.Test;
 
public class commnads1{
	@Test
	public void doTestNavigationCommands() throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	 driver.manage().window().maximize();
	
	 driver.get("https://www.selenium.dev/selenium/web/web-form.html");
	 System.out.println("First URL: " + driver.getCurrentUrl());
	
	 driver.navigate().to("https://www.selenium.dev/");
	 System.out.println("Second URL: " + driver.getCurrentUrl());
	
	 driver.findElement(By.linkText("Downloads"));
	 Thread.sleep(5000);
	
	 driver.navigate().back();
	 System.out.println("After Back: " + driver.getCurrentUrl());
	 Thread.sleep(5000);
	
	 driver.navigate().forward();
	 System.out.println("After Forward: " + driver.getCurrentUrl());
	 Thread.sleep(5000);
	
	 driver.navigate().refresh();
	 System.out.println("After refreshed");
	 
	 driver.quit();
	
	
   /*driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
   driver.navigate().to("https://www.selenium.dev/selenium/web/web-form.html");
   
   driver.findElement(By.linkText("Return to index")).click();*/
	}
	
 
}