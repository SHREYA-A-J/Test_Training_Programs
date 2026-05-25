package com.demo.stepdefinitions;

import org.testng.Assert;
import com.demo.pages.LoginPage;
import com.demo.utils.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

    private final LoginPage loginPage = new LoginPage(DriverFactory.getDriver());

    @Given("user launches the application")
    public void user_launches_the_application() {
        loginPage.openApplication();
    }

    @When("user enters username {string}")
    public void user_enters_username(String username) {
        loginPage.enterUsername(username);
    }

    @And("user enters password {string}")
    public void user_enters_password(String password) {
        loginPage.enterPassword(password);
    }

    @And("user clicks login button")
    public void user_clicks_login_button() {
        loginPage.clickLogin();
    }

    @Then("user should see dashboard")
    public void user_should_see_dashboard() {
        boolean displayed = loginPage.isDashboardDisplayed();
        System.out.println("Dashboard displayed: " + displayed);
        Assert.assertTrue(displayed, "Dashboard is not displayed after login.");
    }

    @Then("user should not see dashboard")
    public void user_should_not_see_dashboard() {
        boolean displayed = loginPage.isDashboardDisplayed();
        System.out.println("Dashboard displayed: " + displayed);
        Assert.assertFalse(displayed, "Dashboard should not be displayed for invalid login.");
    }
}
