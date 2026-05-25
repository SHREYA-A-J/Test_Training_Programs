package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class WebFormTest {
	WebDriver driver;
	
	@BeforeMethod
	public void DoSetUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.selenium.dev/selenium/web/web-form.html");
	}
	
	@Test
	
	public void doTestWebCommands() {
		
		String AppTitle = driver.getTitle();
		System.out.println("The title of the page is ->"+ AppTitle);
		
		//FindElements
		WebElement TextBox = driver.findElement(By.name("my-text"));
		WebElement passwordBox = driver.findElement(By.name("my-password"));
		WebElement textAreaBox = driver.findElement(By.name("my-textarea"));
		WebElement submitBTN = driver.findElement(By.cssSelector(" body > main > div > form > div > div:nth-child(2) > button "));
	    WebElement successMessage=driver.findElement(By.id("message"));
		
		
		//work with text box
		TextBox.clear();
		TextBox.sendKeys("amazon");
		
		//work with pass word box
		passwordBox.clear();
		passwordBox.sendKeys("testing123");
		
		// work with text area box
		 textAreaBox.clear();
		 textAreaBox.sendKeys("This is good expereince to work with box");
		
		// click on submit button
		 submitBTN.click();
		 
		//Element validation
		 Assert.assertTrue(TextBox.isDisplayed(),"Text box is not displayed");
		 Assert.assertTrue(passwordBox.isEnabled(),"Pass word box is not enabled ");
		 
		//get success message
		// WebElement message = driver.findElement(By.id("message"));
		 String actualMessage = successMessage.getText();
		 //String actualMessage = message.getText();
		 
		//assertion
		 Assert.assertEquals(actualMessage,"Receievd!", "Message is not matching");
		 
		 
	}
	
	
	@AfterMethod
	public void TearSetup() {
		driver.quit();
	}
	
	

}
