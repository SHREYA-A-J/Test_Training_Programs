package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class javascroptt {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.flipkart.com");
        
        JavascriptExecutor js = (JavascriptExecutor) driver;
        
        // Get the current page URL using JS
        String url = (String) js.executeScript("return document.URL;");
        System.out.println("Flipkart URL is: " + url);
        
        // Get the domain name
        String domain = (String) js.executeScript("return document.domain;");
        System.out.println("Flipkart Domain is: " + domain);
        js.executeScript("document.body.style.backgroundColor = 'lightblue';");
        
        Long height = (Long) js.executeScript("return window.innerHeight;");
        Long width = (Long) js.executeScript("return window.innerWidth;");
        System.out.println("Viewport size: " + width + "x" + height);
        
        Long loadTime = (Long) js.executeScript("return performance.timing.loadEventEnd - performance.timing.navigationStart;");
        System.out.println("Page Load Time: " + loadTime + " ms");
        js.executeScript("alert('Hello from Selenium + JSExecutor!');");




        
        driver.quit();
    }
}
