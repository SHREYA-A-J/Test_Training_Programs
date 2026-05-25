package tests;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTitleUsingJS {
	public static void main(String args[]) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com");
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		String title = (String) js.executeScript("return document.title;");
		System.out.println("Flipkartss Title is: " + title);
		
		driver.quit();
	}

}
