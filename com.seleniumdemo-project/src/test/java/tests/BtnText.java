package tests;
 
import java.time.Duration;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
 
import org.testng.annotations.Test;
 
public class BtnText {
	
	@Test
	public void doCaptureDefaultTextSrchBox() throws InterruptedException {
		    WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.get("https://www.selenium.dev/selenium/web/web-form.html");
	        Thread.sleep(2000);
	        WebElement submitBTN = driver.findElement(By.cssSelector("form button"));
	        System.out.println("Capture submit button text - > " + submitBTN.getAttribute(" "));
	        
	}
 
}
 
 