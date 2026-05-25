package com.training.theinternet.base;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.training.theinternet.core.ConfigReader;
import com.training.theinternet.core.DriverFactory;

public class BaseTest {

    private static final Logger logger = LogManager.getLogger(BaseTest.class);

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        String browser = ConfigReader.getProperty("browser");
        logger.info("Starting browser: {}", browser);

        driver = DriverFactory.createDriver(browser);

        if (driver != null) {
            logger.info("Browser started successfully");
        } else {
            logger.error("DriverFactory returned null WebDriver for browser: {}", browser);
            throw new IllegalStateException("WebDriver initialization failed for browser: " + browser);
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            try {
                logger.info("Closing browser");
                driver.quit();
                logger.info("Browser closed successfully");
            } catch (Exception e) {
                logger.warn("Exception while closing the browser", e);
            } finally {
                driver = null;
            }
        }
    }

    public WebDriver getDriver() {
        return driver;
    }

    /** Captures a screenshot and returns the absolute file path (or null on error). */
    public String captureScreenshot(String testName) {
        if (driver == null) {
            logger.warn("captureScreenshot called but driver is null");
            return null;
        }
        if (!(driver instanceof TakesScreenshot)) {
            logger.warn("Driver does not support TakesScreenshot");
            return null;
        }

        try {
            File sourceFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String timeStamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String fileName = testName + "_" + timeStamp + ".png";

            Path destinationDir = Path.of("test-output", "screenshots");
            Files.createDirectories(destinationDir);
            Path destinationPath = destinationDir.resolve(fileName);

            Files.copy(sourceFile.toPath(), destinationPath, StandardCopyOption.REPLACE_EXISTING);

            String absolutePath = destinationPath.toFile().getAbsolutePath();
            logger.info("Screenshot saved at: {}", absolutePath);
            return absolutePath;

        } catch (IOException exception) {
            logger.error("Unable to capture screenshot", exception);
            return null;
        }
    }
}