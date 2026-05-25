package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.Test;

public class findtheDefaultText {
	
	@Test
	
	public void doCaptureDefaultTextSearchBox() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com");	
		Thread.sleep(2000);
		String searchBoxText=driver.findElement(By.name("q")).getAttribute("placeholder");
		System.out.println("The Default text present in the search box is -> : " + searchBoxText);
		
		//user entered text
		driver.findElement(By.name("q")).sendKeys("Mobile");
		Thread.sleep(5000);
		String userEnteredText = driver.findElement(By.name("q")).getAttribute("value");
		System.out.println("Capture the user entered text -> : " + userEnteredText);
		
		
	}

}
