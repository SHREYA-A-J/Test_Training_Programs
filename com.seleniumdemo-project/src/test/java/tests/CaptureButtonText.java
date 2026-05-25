package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CaptureButtonText {
 public static void main(String args[]) {
	 WebDriver driver = new ChromeDriver();
	 
	 driver.get("https://www.selenium.dev/selenium/web/web-form.html");
	 
	 //locate submit button
	 WebElement submitButton = driver.findElement(By.xpath("//button[normalize-space()='Submit']"));
	 
	 //cpature button text and size
	 String buttonText = submitButton.getText();
	 System.out.println(submitButton.getSize());
	 
	 String tagName = submitButton.getTagName();
	 System.out.println("Button tag name is: " + tagName);

	 
	 String bgColor = submitButton.getCssValue("background-color");
	 System.out.println("Button background color is: " + bgColor);

	 System.out.println("Button text is: " + buttonText );
	 System.out.println("Button location is: " + submitButton.getLocation());

	 driver.quit();
	 
	 		
	 		
 }

}
