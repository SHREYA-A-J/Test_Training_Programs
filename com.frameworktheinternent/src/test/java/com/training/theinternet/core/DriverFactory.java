package com.training.theinternet.core;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public final class DriverFactory {
    private static final Logger logger = LogManager.getLogger(DriverFactory.class);

    private DriverFactory() { }

    public static WebDriver createDriver(String browserName) {
        WebDriver driver;
        switch (browserName.toLowerCase()) {
            case "edge":
                EdgeOptions edgeOptions = new EdgeOptions();
                edgeOptions.addArguments("--start-maximized");
                driver = new EdgeDriver(edgeOptions);
                break;

            case "firefox":
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                driver = new FirefoxDriver(firefoxOptions);
                driver.manage().window().maximize();
                break;

            case "chrome":
            default:
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--remote-allow-origins=*");
                chromeOptions.addArguments("--start-maximized");
                driver = new ChromeDriver(chromeOptions);
                break;
        }

        long waitSeconds = ConfigReader.getLongProperty("explicitWaitSeconds");
        logger.info("Applying page load timeout: {} seconds", waitSeconds);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(waitSeconds));
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        return driver;
    }
}