package com.training.theinternet.base;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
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
import com.training.theinternet.core.DriverFactory;
public class BaseTest {
private static final Logger logger = LogManager.getLogger(BaseTest.class);
protected WebDriver driver;
@BeforeMethod
public void setUp() {
String browser = ConfigReader.getProperty("browser");
logger.info("Starting browser: {}", browser);
driver = DriverFactory.createDriver(browser);
logger.info("Browser started successfully");
}
@AfterMethod(alwaysRun = true)
public void tearDown() {
if (driver != null) {
logger.info("Closing browser");
driver.quit();
}
}
public WebDriver getDriver() {
return driver;
}
public String captureScreenshot(String testName) {
if (driver == null) {
return null;
}
try {
File sourceFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
String timeStamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
File destinationDirectory = new File("test-output/screenshots");
if(!destinationDirectory.exists()){
destinationDirectory.mkdirs();
}
Filedestination File = newFile(destinationDirectory,testName+"_"+timeStamp+".png");
Files.copy(sourceFile.toPath(),destinationFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
logger.info("Screenshotsavedat:{}",destinationFile.getAbsolutePath());
returndestinationFile.getAbsolutePath();
}catch(IOExceptionexception){
logger.error("Unabletocapturescreenshot",exception);
returnnull;
}
}
private Filedestination newFile(File destinationDirectory, String string) {
	// TODO Auto-generated method stub
	return null;
}
}