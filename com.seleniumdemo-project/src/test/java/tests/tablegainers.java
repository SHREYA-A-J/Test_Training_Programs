package tests;
import java.time.Duration;
import java.util.List;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
 
public class tablegainers{
@Test
public void testTable() {
  String company="Page Industries"; // find the current price
  
  String url = "https://money.rediff.com/gainers/bse/daily/groupa?src=gain_lose";
  
  WebDriver driver = new ChromeDriver();
 
  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
      driver.manage().window().maximize();
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
      // 18) Implicit wait: Selenium waits up to 5 seconds to find elements
      driver.get(url);
  
  List<WebElement> names = driver.findElements(By.xpath("//table[@class='dataTable']/tbody/tr/td[1]"));
  List<WebElement> prices = driver.findElements(By.xpath("//table[@class='dataTable']/tbody/tr/td[4]"));

  System.out.println("Total companies "+ names.size());
  System.out.println("Total prices "+ prices.size());
  
  
  for(int i=0;i<names.size();i++) {
  if(company.equals(names.get(i).getText())) {
  System.out.println(names.get(i).getText()+" -- "+ prices.get(i).getText());
  break;
  }
  }
}
}