package tests;

import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class javacsrptscroll {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
        
        driver.get("https://www.google.com");
        
        JavascriptExecutor js = (JavascriptExecutor) driver;
        
        // Scroll down by 1000 pixels
        js.executeScript("window.scrollBy(0,1000)");
        
        // Pause for a moment to see the effect (optional)
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Scroll back up
        js.executeScript("window.scrollBy(0,-1000)");
        
        driver.quit();
    }
}
