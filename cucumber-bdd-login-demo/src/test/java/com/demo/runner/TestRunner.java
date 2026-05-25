package com.demo.runner; 
 
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions; 
 
@CucumberOptions( 
        features = "src/test/resources/features", 
        glue = {"com.demo.stepdefinitions", "com.demo.hooks"}, 
        plugin = {"pretty", "html:target/cucumber-report.html"}, 
        monochrome = true 
) 
public class TestRunner extends AbstractTestNGCucumberTests { 
    // No code needed here 
} 