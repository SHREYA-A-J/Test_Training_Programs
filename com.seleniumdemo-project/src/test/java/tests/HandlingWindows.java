package tests;
 
import java.time.Duration;
import java.util.Set;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
 
public class HandlingWindows {
 
    public static void main(String[] args) throws InterruptedException {
    	//Open site → click Click Here → new window opens → switch to new window →
    	//capture text → close child window → switch back to parent window.
 
        // Launch browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
 
        // Launch application
        driver.get("https://the-internet.herokuapp.com/windows");
 
        // Capture parent window ID
        String parentWindow = driver.getWindowHandle();
        System.out.println("Parent Window ID: " + parentWindow);
        System.out.println("Parent Window Title: " + driver.getTitle());
 
        // Click on link that opens new window
        driver.findElement(By.linkText("Click Here")).click();
 
        // Get all window IDs
        Set<String> allWindows = driver.getWindowHandles();
        System.out.println("Total Windows Opened: " + allWindows.size());
 
        // Switch to child window
        for (String window : allWindows) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                System.out.println("Switched to Child Window");
                System.out.println("Child Window Title: " + driver.getTitle());
 
                // Capture text from child window
                String childText = driver.findElement(By.tagName("h3")).getText();
                System.out.println("Text in Child Window: " + childText);
 
                // Close child window
               driver.close();
                System.out.println("Child Window Closed");
            }
        }
 
        // Switch back to parent window
        driver.switchTo().window(parentWindow);
        System.out.println("Back to Parent Window");
        System.out.println("Parent Window Title Again: " + driver.getTitle());
 
        // Close parent window
        //driver.quit();
    }
}
 
 