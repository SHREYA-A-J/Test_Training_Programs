package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class ClickableWaitDemo {
	@Test
	public static void main(String args[]) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/dynamic_controls");
				
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement removeButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Remove']")));
		
		//Syntax to design own xpath
		//Anchor tag[@propertyname = 'propertyvalue']
		
		removeButton.click();
		WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("message")));
		
		System.out.println("Message: "+ message.getText());
		
		driver.quit();
		
		
	}
	

}
