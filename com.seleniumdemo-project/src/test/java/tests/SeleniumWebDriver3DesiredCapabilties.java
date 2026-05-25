package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;
 
public class SeleniumWebDriver3DesiredCapabilties {
	@Test
	public void doTestDesiredCapabilites() {
		DesiredCapabilities dc = new DesiredCapabilities();
		dc.setCapability("browserName", "chrome");
		dc.setCapability("acceptInsureCerts", "true");
		
		WebDriver driver = new ChromeDriver();
		try {
			
		
		driver.get("https://the-internet.herokuapp.com");
	System.out.println("The title name is -> : " +driver.getTitle());	
	}finally {
		driver.quit();
	}
	}
 
}