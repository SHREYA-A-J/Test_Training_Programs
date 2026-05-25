package tests;
 
import java.time.Duration;
import java.util.List;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
 
public class radiobuttons {
 
    @Test
    public void captureTwoRadioButtons() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
 
     
        String url = "https://demo.guru99.com/test/radio.html";
        driver.navigate().to(url);
 
        List<WebElement> radioButtons = driver.findElements(By.cssSelector("input[type='radio']"));
 
        WebElement radio1 = radioButtons.get(0);
        WebElement radio2 = radioButtons.get(1);
 
        System.out.println("Before action:");
        System.out.println("Radio1 selected? " + radio1.isSelected());
        System.out.println("Radio2 selected? " + radio2.isSelected());
 
 
        radio1.click();
        System.out.println("After clicking Radio1:");
        System.out.println("Radio1 selected? " + radio1.isSelected());
        System.out.println("Radio2 selected? " + radio2.isSelected());
 
       
        radio2.click();
        System.out.println("After clicking Radio2:");
        System.out.println("Radio1 selected? " + radio1.isSelected());
        System.out.println("Radio2 selected? " + radio2.isSelected());
 
        driver.quit();
    }
}
 
 