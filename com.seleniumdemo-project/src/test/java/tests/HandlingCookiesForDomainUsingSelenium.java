 
package tests;
 
import java.time.Duration;
import java.util.Set;
 
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
 
public class HandlingCookiesForDomainUsingSelenium {
 
	@Test
	public void cookiesHandling() {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.get("https://the-internet.herokuapp.com/");
		
		Cookie mycookie=new Cookie("traineeCookie", "traine123");
		driver.manage().addCookie(mycookie);
		
		Cookie fetched=driver.manage().getCookieNamed("traineeCookie");
		System.out.println("My cookie name is -> "+fetched.getValue());
		
		Assert.assertNotNull(fetched,"Cookies was not addes!");
		Assert.assertEquals(fetched.getValue(),"traine123","Cookie value mismatch");
		
		System.out.println("Added Cookies: "+fetched);
		
		Set<Cookie> all=driver.manage().getCookies();
		
		System.out.println("Total Cookies now -> "+all.size());
		
		for(Cookie c:all) {
			System.out.println("Cookie -> "+c.getName()+" = "+c.getValue());
			
			driver.manage().deleteCookieNamed("traineeCookie");
			
			Cookie afterDelete = driver.manage().getCookieNamed("traineeCookie");
			Assert.assertNull(afterDelete, "Cookie was not deleted!");
			
			System.out.println("Deleted cookie trainerCookie");
			
			driver.manage().deleteAllCookies();
			
			Assert.assertEquals(driver.manage().getCookies().size(),0,"All cookies were not deleted!");
			System.out.println("Deleted ALL cookies");
		}
		
	}
}
 