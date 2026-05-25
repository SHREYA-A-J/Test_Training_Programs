package tests;
 
import java.time.Duration;
import java.util.List;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
 
public class checkboxes {
 
@Test  
	
	public void captureCheckboxes(){
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		String url="https://the-internet.herokuapp.com/checkboxes";
		driver.navigate().to(url);
		
		List<WebElement> checkboxes= driver.findElements(By.cssSelector("#checkboxes input[type='checkbox']"));
		
		System.out.println("Total checkboxes found: "+checkboxes.size());
		
		WebElement checkbox1=checkboxes.get(0);
		WebElement checkbox2=checkboxes.get(1);
		System.out.println("Before action:");
		System.out.println("Checkbox1 selected? " + checkbox1.isSelected());
		System.out.println("Checkbox2 selected? " + checkbox2.isSelected());
}}