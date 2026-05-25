package com.demo.steps; 

 

import org.openqa.selenium.By; 

import org.openqa.selenium.WebDriver; 

import org.testng.Assert; 

 

import com.demo.utils.DriverFactory; 

 

import io.cucumber.java.en.Given; 

import io.cucumber.java.en.Then; 

import io.cucumber.java.en.When; 

 

public class LoginSteps { 

 

    WebDriver driver = DriverFactory.getDriver(); 

 

    @Given("user is on the login page") 

    public void user_is_on_the_login_page() { 

        driver = DriverFactory.getDriver(); 

        driver.get("https://the-internet.herokuapp.com/login"); 

    } 

 

    @When("user enters valid username and password") 

    public void user_enters_valid_username_and_password() { 

        driver.findElement(By.id("username")).sendKeys("tomsmith"); 

        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!"); 

    } 

 

    @When("user enters invalid username and invalid password") 

    public void user_enters_invalid_username_and_invalid_password() { 

        driver.findElement(By.id("username")).sendKeys("wrongUser"); 

        driver.findElement(By.id("password")).sendKeys("wrongPass"); 

    } 

 

    @When("user clicks the login button") 

    public void user_clicks_the_login_button() { 

        driver.findElement(By.cssSelector("button[type='submit']")).click(); 

    } 

 

    @Then("user should see the secure area message") 

    public void user_should_see_the_secure_area_message() { 

        String flashMessage = driver.findElement(By.id("flash")).getText(); 

        Assert.assertTrue(flashMessage.contains("You logged into a secure area!"), 

                "Expected success message was not displayed."); 

    } 

 

    @Then("user should see an error message") 

    public void user_should_see_an_error_message() { 

        String flashMessage = driver.findElement(By.id("flash")).getText(); 

        Assert.assertTrue(flashMessage.contains("Your username is invalid!"), 

                "Expected error message was not displayed."); 

    } 

} 