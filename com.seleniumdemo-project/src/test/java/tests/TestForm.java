package tests;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
 
public class TestForm {
    WebDriver driver;
    WebDriverWait wait;
 
    @BeforeMethod
    public void DoSetUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");
    }
 
    @Test
    public void getTitle() {
        String title = driver.getTitle();
        System.out.println("The title of page is -> " + title);
 
        WebElement text = driver.findElement(By.name("my-text"));
        WebElement password = driver.findElement(By.name("my-password"));
        WebElement textArea = driver.findElement(By.name("my-textarea"));
        WebElement submit = driver.findElement(By.cssSelector("form button"));
 
        text.clear();
        text.sendKeys("Varshith");
 
        password.clear();
        password.sendKeys("RS");
 
        textArea.clear();
        textArea.sendKeys("varshith is good");
 
        submit.click();
 
        // Re-locate success message AFTER submit
        WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("message")));
        String actualMessage = successMessage.getText();
 
        // Assert that success message is shown
        Assert.assertEquals(actualMessage, "Received!", "Form submission failed!");
    }
 
    @AfterMethod
    public void TearDown() {
        driver.quit();
    }
}