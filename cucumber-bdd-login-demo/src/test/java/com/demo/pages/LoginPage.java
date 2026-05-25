package com.demo.pages; 
 
import java.time.Duration; 
 
import org.openqa.selenium.By; 
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.WebElement; 
import org.openqa.selenium.support.ui.ExpectedConditions; 
import org.openqa.selenium.support.ui.WebDriverWait; 
 
public class LoginPage { 
 
    private final WebDriver driver; 
    private final WebDriverWait wait; 
 
    private final By usernameTextBox = By.name("username"); 
    private final By passwordTextBox = By.name("password"); 
    private final By loginButton = By.xpath("//button[@type='submit']"); 
    private final By dashboardHeader = By.xpath("//h6[text()='Dashboard']"); 
 
    public LoginPage(WebDriver driver) { 
        this.driver = driver; 
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20)); 
    } 
 
    public void openApplication() { 
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"); 
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameTextBox)); 
    } 
 
    public void enterUsername(String username) { 
        WebElement usernameElement = wait.until( 
                ExpectedConditions.visibilityOfElementLocated(usernameTextBox)); 
        usernameElement.clear(); 
        usernameElement.sendKeys(username); 
    } 
 
    public void enterPassword(String password) { 
        WebElement passwordElement = wait.until( 
                ExpectedConditions.visibilityOfElementLocated(passwordTextBox)); 
        passwordElement.clear(); 
        passwordElement.sendKeys(password); 
    } 
 
    public void clickLogin() { 
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click(); 
    } 
 
    public boolean isDashboardDisplayed() { 
        wait.until(ExpectedConditions.urlContains("/dashboard")); 
        return wait.until( 
                ExpectedConditions.visibilityOfElementLocated(dashboardHeader)).isDisplayed(); 
    } 
   
}