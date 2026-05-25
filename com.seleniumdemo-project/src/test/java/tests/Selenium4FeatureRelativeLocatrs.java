package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.openqa.selenium.support.locators.RelativeLocator.with;

import org.testng.annotations.Test;

public class Selenium4FeatureRelativeLocatrs {
	
	@Test
	
	public void doCaptureDefaultTextSearchBox() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		driver.get("https://the-internet.herokuapp.com/login");	
	    Thread.sleep(2000);
	    
	    WebElement usernameLabel = driver.findElement(By.cssSelector("label[for='username']"));
	    WebElement passwordLabel = driver.findElement(By.cssSelector("label[for='password']"));
	    
	    WebElement usernameInput = driver.findElement(with(By.tagName("input")).below(usernameLabel));
	    WebElement passwordInput = driver.findElement(with(By.tagName("input")).below(passwordLabel));
	    
	    usernameInput.sendKeys("tomsmith");
	    passwordInput.sendKeys("SuperSecretPassword!");
	    
	    driver.findElement(By.cssSelector("button[type='submit']")).click();
	    driver.quit();
	}
	
}