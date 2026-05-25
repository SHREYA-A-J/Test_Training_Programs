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
 
public class Demo_Dropdown_Select {
@Test
	
	public void captureLinks() throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		String url="https://the-internet.herokuapp.com/dropdown";
		driver.navigate().to(url);
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement dropdownElement=wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.id("dropdown"))
		);
		
		Select dropdown=new Select(dropdownElement);
		
		List<WebElement> allOptions=dropdown.getOptions();
		
		System.out.println("Total option found : "+allOptions.size());
		
		for(WebElement opt:allOptions) {
			System.out.println("Option Text = "+opt.getText()
			+ " | attribute= "+opt.getAttribute("value"));
		}
		
		dropdown.selectByVisibleText("Option 1");
		
		System.out.println("Selected(Visible Text): " + dropdown.getFirstSelectedOption().getText());
		
	}
}
 