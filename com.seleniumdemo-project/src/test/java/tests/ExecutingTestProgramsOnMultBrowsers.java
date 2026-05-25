package tests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class ExecutingTestProgramsOnMultBrowsers {
	public static void main(String args[]) {
		WebDriver driver = null;
		
		String browser = "firefox";
		
		if(browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}
		else if(browser.equalsIgnoreCase("Firefox")) {
			driver  = new FirefoxDriver();
		}
		else {
			System.out.println("Invalid browser name");
		}
		if(driver != null) {
			driver.manage().window().maximize();
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
			driver.get("https://www.flipkart.com");
			
			String gtitle = driver.getTitle();
			System.out.println("The flipkart title is -> " + gtitle);
			
		}
	}

}
