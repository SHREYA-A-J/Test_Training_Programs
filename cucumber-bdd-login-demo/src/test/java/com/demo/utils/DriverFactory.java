package com.demo.utils; 
 
import java.time.Duration; 
 
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.chrome.ChromeDriver; 
 
public class DriverFactory { 
 
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>(); 
 
    private DriverFactory() { 
        // private constructor to prevent object creation 
    } 
 
    public static void initDriver() { 
        if (driver.get() == null) { 
            WebDriver webDriver = new ChromeDriver(); 
            webDriver.manage().window().maximize(); 
            webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); 
            driver.set(webDriver); 
        } 
    } 
 
    public static WebDriver getDriver() { 
        return driver.get(); 
    } 
 
    public static void quitDriver() { 
        if (driver.get() != null) { 
            driver.get().quit(); 
            driver.remove(); 
        } 
    } 
} 