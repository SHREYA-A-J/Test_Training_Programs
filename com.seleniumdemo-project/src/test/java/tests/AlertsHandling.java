package tests;
 
import java.time.Duration;
 
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
 
public class AlertsHandling {
	@Test
	public void doTestAlerts() {
		WebDriver driver = new 	ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.navigate().to("https://mail.rediff.com");
		driver.findElement(By.linkText("Sign in")).click();
		driver.findElement(By.name("proceed")).click();
		
		Alert alert = driver.switchTo().alert();
		String textOnAlert = alert.getText();
		System.out.println("The alert text is: ->" +textOnAlert);
		
		//Accept the alert
		alert.accept();
				
		//Dismiss Alert
		//alert.dismiss();
				
		//Move back to default content
		driver.switchTo().defaultContent();

	}
 
}
 