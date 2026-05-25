package tests;
import java.time.Duration;
import java.util.List;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
 
public class clickabledemooo1 {
@Test
	
	public void captureCheckboxes(){
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		String url="https://the-internet.herokuapp.com/dynamic_controls";
		driver.navigate().to(url);
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement removeButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Remove']")));
		removeButton.click();
		WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("message")));
		System.out.println("Message: " + message.getText());
		driver.quit();
}
}


