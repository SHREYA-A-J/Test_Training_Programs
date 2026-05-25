package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class JavaScriptLinkExecutor {
	public static void main(String args[]) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
	
	driver.get("https://www.google.com");
	
	JavascriptExecutor js = (JavascriptExecutor) driver;
	WebElement gmailLink = driver.findElement(By.linkText("Gmail"));
	js.executeScript("arguments[0].click();", gmailLink);
    

    System.out.println("Page title after click: " + driver.getTitle());
	
	
    
    driver.quit();
	}

}
