package tests;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class javasript {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
        
        driver.get("https://www.google.com");
        
        JavascriptExecutor js = (JavascriptExecutor) driver;
        
        // Locate the search box
        WebElement searchBox = driver.findElement(By.name("q"));
        
        // Type "Laptop" into the search box using JS
        js.executeScript("arguments[0].value='Laptop';", searchBox);
        
        // Optionally, submit the form
        js.executeScript("arguments[0].form.submit();", searchBox);
        
        System.out.println("Page title after search: " + driver.getTitle());
        
        driver.quit();
    }
}
