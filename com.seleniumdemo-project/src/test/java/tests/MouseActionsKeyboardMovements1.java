package tests;
 
import java.time.Duration;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
public class MouseActionsKeyboardMovements1 {
 
	private WebDriver driver;
	private WebDriverWait wait;
	private Actions actions;
	@BeforeMethod
	
	public void DoSetUp(){
	   driver =new ChromeDriver();
	   driver.manage().window().maximize();
	   wait=new WebDriverWait(driver,Duration.ofSeconds(5));
	   actions =new Actions(driver);
	   
	
 
	}
	@Test
	public void demo_hoverAction() {
		driver.get("https://the-internet.herokuapp.com/hovers");
		WebElement firstFigure = driver.findElements(By.cssSelector(".figure")).get(0);
		actions.moveToElement(firstFigure)
		       .pause(Duration.ofMillis(4000))
		       .perform();
		
	WebElement caption = firstFigure.findElement(By.cssSelector(".figcaption h5"));
	wait.until(ExpectedConditions.visibilityOf(caption));
	System.out.println("Hover text=" + caption.getText());
	Assert.assertTrue(caption.getText().toLowerCase().contains("user"),"Caption should show user text after hover");
	}
}
 