 
package tests;
import java.time.Duration;
import java.util.Set;
 
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
 
public class Handlingwindows1 {
	@Test
	public void doTestAlerts() throws InterruptedException {
		WebDriver driver = new 	ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
		driver.navigate().to("https://the-internet.herokuapp.com/windows");
		 String parentWindow = driver.getWindowHandle();
	        System.out.println("Parent Window ID: " + parentWindow);
	        System.out.println("Parent Window Title: " + driver.getTitle());
	
	        // Click on link that opens new window
	        driver.findElement(By.linkText("Click Here")).click();
	
	        // Get all window IDs
	        Set<String> allWindows = driver.getWindowHandles();
	        System.out.println("Total Windows Opened: " + allWindows.size());
	
	        // Switch to child window
	        for (String window : allWindows) {
	            if (!window.equals(parentWindow)) {
	                driver.switchTo().window(window);
	                System.out.println("Switched to Child Window");
	                System.out.println("Child Window Title: " + driver.getTitle());
	
	                // Capture text from child window
	                String childText = driver.findElement(By.tagName("h3")).getText();
	                System.out.println("Text in Child Window: " + childText);
	                Thread.sleep(2000);
	                // Close child window
	               driver.close();
	                System.out.println("Child Window Closed");
	            }
	        }
	
	        // Switch back to parent window
	        driver.switchTo().window(parentWindow);
	        System.out.println("Back to Parent Window");
	        System.out.println("Parent Window Title Again: " + driver.getTitle());
	
	        // Close parent window
	        //driver.quit();
	    }
	}
 
 
 
 