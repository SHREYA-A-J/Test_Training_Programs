package com.training.theinternet.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SecureAreaPage extends BasePage {
    private static final Logger logger = LogManager.getLogger(SecureAreaPage.class);

    private final By secureAreaHeading = By.cssSelector("div.example h2");
    private final By flashMessage = By.id("flash");
    private final By logoutButton = By.cssSelector("a.button.secondary.radius");

    public SecureAreaPage(WebDriver driver) {
        super(driver);
    }

    public boolean isUserOnSecureAreaPage() {
        boolean result = isDisplayed(secureAreaHeading)
                         && getText(secureAreaHeading).contains("Secure Area");
        logger.info("User on secure area page: {}", result);
        return result;
    }

    public String getSuccessMessage() {
        return getText(flashMessage);
    }

    public void clickLogout() {
        logger.info("Clicking logout button");
        click(logoutButton);
    }
}
