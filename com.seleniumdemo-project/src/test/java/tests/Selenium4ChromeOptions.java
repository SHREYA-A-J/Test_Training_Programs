package tests;

import org.openqa.selenium.Capabilities;
import org.openqa.selenium.HasCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;
import org.openqa.selenium.remote.*;

public class Selenium4ChromeOptions {
	
	@Test
	 
	public void localCapabilities_modernOptions_demo() {
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("---start-maximized");
		options.addArguments("--imcognito");
		options.addArguments("--disable-notifications");
		options.setAcceptInsecureCerts(true);
		
		WebDriver driver = new ChromeDriver(options);
		try {
			driver.get("https://the-internet.herokuapp.com/");
			
			Capabilities caps = ((HasCapabilities) driver).getCapabilities();
			System.out.println("Browser: " + caps.getBrowserName());
			System.out.println("Browser Version : " + caps.getBrowserVersion());
			System.out.println("Platform : " + caps.getPlatformName());
			
		}
		finally {
			driver.quit();
		}
	}

}
