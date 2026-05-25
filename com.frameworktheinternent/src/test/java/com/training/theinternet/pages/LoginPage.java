package com.training.theinternet.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private static final Logger logger = LogManager.getLogger(LoginPage.class);

    private final By usernameTextBox = By.id("username");
    private final By passwordTextBox = By.id("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By flashMessage = By.id("flash");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open(String url) {
        logger.info("Opening URL: {}", url);
        driver.get(url);
        return this;
    }

    public SecureAreaPage loginWithValidCredentials(String username, String password) {
        logger.info("Attempting valid login with username: {}", username);
        type(usernameTextBox, username);
        type(passwordTextBox, password);
        click(loginButton);
        return new SecureAreaPage(driver);
    }

    public String loginWithInvalidCredentials(String username, String password) {
        logger.info("Attempting invalid login with username: {}", username);
        type(usernameTextBox, username);
        type(passwordTextBox, password);
        click(loginButton);
        return getText(flashMessage);
    }
}
