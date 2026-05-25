package tests;
import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
 
public class fluentwaitdemo1 {
 
@Test
	
	public void fluent(){
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		String url="https://the-internet.herokuapp.com/dynamic_loading/1";
		driver.navigate().to(url);
		driver.findElement(By.xpath("//button[text() = 'Start']")).click();
		Wait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(20))
                .pollingEvery(Duration.ofSeconds(2))
                .ignoring(NoSuchElementException.class);
 
		WebElement finishText = wait.until(d -> d.findElement(By.id("finish")));
		System.out.println("Loaded text is" +finishText.getText());
		driver.quit();
}
		
		
}