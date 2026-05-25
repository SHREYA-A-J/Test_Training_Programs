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

public class testtt {
    WebDriver driver;

    @BeforeMethod
    public void DoSetUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");
    }

    @Test
    public void doTestWebCommands() {
        String AppTitle = driver.getTitle();
        System.out.println("The title of the page is -> " + AppTitle);

        WebElement textBox = driver.findElement(By.name("my-text"));
        WebElement passwordBox = driver.findElement(By.name("my-password"));
        WebElement textAreaBox = driver.findElement(By.name("my-textarea"));
        WebElement submitBTN = driver.findElement(By.cssSelector("form button"));

        textBox.clear();
        textBox.sendKeys("amazon");

        passwordBox.clear();
        passwordBox.sendKeys("testing123");

        textAreaBox.clear();
        textAreaBox.sendKeys("This is good experience to work with box");

        submitBTN.click();

        // Wait until the new page loads and message is visible
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement successMessage = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("message"))
        );

        String actualMessage = successMessage.getText().trim(); // trim extra spaces

        Assert.assertTrue(textBox.isDisplayed(), "Text box is not displayed");
        Assert.assertTrue(passwordBox.isEnabled(), "Password box is not enabled");
        Assert.assertEquals(actualMessage, "Received!", "Message is not matching");
    }
    @AfterMethod
    public void TearDown() {
        driver.quit();
    }
}
