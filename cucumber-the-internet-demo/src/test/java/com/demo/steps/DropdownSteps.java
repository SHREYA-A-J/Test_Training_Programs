package com.demo.steps; 

 

import org.openqa.selenium.By; 

import org.openqa.selenium.WebDriver; 

import org.openqa.selenium.support.ui.Select; 

import org.testng.Assert; 

 

import com.demo.utils.DriverFactory; 

 

import io.cucumber.java.en.Given; 

import io.cucumber.java.en.Then; 

import io.cucumber.java.en.When; 

 

public class DropdownSteps { 

 

    WebDriver driver = DriverFactory.getDriver(); 

 

    @Given("user is on the dropdown page") 

    public void user_is_on_the_dropdown_page() { 

        driver = DriverFactory.getDriver(); 

        driver.get("https://the-internet.herokuapp.com/dropdown"); 

    } 

 

    @When("user selects {string} from the dropdown") 

    public void user_selects_from_the_dropdown(String optionText) { 

        Select dropdown = new Select(driver.findElement(By.id("dropdown"))); 

        dropdown.selectByVisibleText(optionText); 

    } 

 

    @Then("selected option should be {string}") 

    public void selected_option_should_be(String expectedOption) { 

        Select dropdown = new Select(driver.findElement(By.id("dropdown"))); 

        String actualOption = dropdown.getFirstSelectedOption().getText(); 

        Assert.assertEquals(actualOption, expectedOption, "Selected option is not matching."); 

    } 

} 