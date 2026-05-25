package com.demo.hooks; 

 

import java.time.Duration; 

 

import org.openqa.selenium.WebDriver; 

import org.openqa.selenium.chrome.ChromeDriver; 

import org.openqa.selenium.chrome.ChromeOptions; 

 

import com.demo.utils.DriverFactory; 

 

import io.cucumber.java.After; 

import io.cucumber.java.Before; 

 

public class Hooks { 

 

    @Before 

    public void setUp() { 

        ChromeOptions options = new ChromeOptions(); 

        options.addArguments("--start-maximized"); 

 

        WebDriver driver = new ChromeDriver(options); 

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); 

 

        DriverFactory.setDriver(driver); 

 

        System.out.println("Browser started before scenario"); 

    } 

 

    @After 

    public void tearDown() { 

        DriverFactory.quitDriver(); 

        System.out.println("Browser closed after scenario"); 

    } 

} 