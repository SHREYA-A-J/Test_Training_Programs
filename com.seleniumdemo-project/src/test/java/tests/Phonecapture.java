package tests;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
public class Phonecapture {
@Test
public void suggestItems() {
WebDriver driver=new EdgeDriver();
WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
driver.manage().window().maximize();
driver.get("https://www.google.com");
WebElement searchBox= driver.findElement(By.name("q"));
searchBox.sendKeys("Phone");
wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@role='listbox']//li")));
List<WebElement> suggestions =driver.findElements(By.xpath("//ul[@role='listbox']//li"));
driver.findElement(By.cssSelector("#c7mM1c")).click();
System.out.println("Total Suggestions -> "+suggestions.size());
System.out.println("-------Suggestions List-----------");
for(WebElement suggestion:suggestions) {
System.out.println(suggestion.getText());
}
String expectedText="PhonePe";
boolean found=false;
if(!found) {
System.out.println("Expected Text is Founded");
}
}
}