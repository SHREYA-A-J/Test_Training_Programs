package tests;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Actions11 {

    private WebDriver driver;
    private WebDriverWait wait;
    private Actions actions;

    @BeforeMethod
    public void DoSetUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        actions = new Actions(driver);
    }

    @Test
    public void demo_hoverAction() {
        driver.get("https://the-internet.herokuapp.com/hovers");
        WebElement firstFigure = driver.findElements(By.cssSelector(".figure")).get(0);

        actions.moveToElement(firstFigure)
               .pause(Duration.ofMillis(2000))
               .perform();

        WebElement caption = firstFigure.findElement(By.cssSelector(".figcaption h5"));
        wait.until(ExpectedConditions.visibilityOf(caption));
        System.out.println("Hover text = " + caption.getText());
        Assert.assertTrue(caption.getText().toLowerCase().contains("user"),
                "Caption should show user text after hover");
    }


    @Test
    public void demo_rightClickAction() {
        driver.get("https://the-internet.herokuapp.com/context_menu");
        WebElement hotSpot = driver.findElement(By.id("hot-spot"));

        actions.contextClick(hotSpot).perform();

        String alertText = driver.switchTo().alert().getText();
        System.out.println("Alert text after right-click: " + alertText);

        Assert.assertTrue(alertText.contains("context menu"),
                "Alert should mention context menu after right-click");

        driver.switchTo().alert().accept();
    }
    
    
    @Test
    public void demo_keyboardAction() {
        driver.get("https://the-internet.herokuapp.com/key_presses");
        WebElement body = driver.findElement(By.tagName("body"));

        // Simulate pressing the ARROW_DOWN key
        actions.sendKeys(body, Keys.ARROW_DOWN).perform();

        WebElement result = driver.findElement(By.id("result"));
        wait.until(ExpectedConditions.visibilityOf(result));
        System.out.println("Key press result = " + result.getText());

        Assert.assertTrue(result.getText().contains("DOWN"),
                "Result should show DOWN after pressing Arrow Down key");
}
    @Test
    public void demo_clickAndHoldRelease() {
        driver.get("https://the-internet.herokuapp.com/drag_and_drop");
        WebElement source = driver.findElement(By.id("column-a"));
        WebElement target = driver.findElement(By.id("column-b"));

        // Click and hold source, move to target, then release
        actions.clickAndHold(source)
               .moveToElement(target)
               .pause(Duration.ofSeconds(2))
               .release()
               .perform();

        // Verify that the source element has been moved
        String targetText = target.getText();
        System.out.println("After click-and-hold release, target contains: " + targetText);
        Assert.assertTrue(targetText.contains("A"),
                "Target should contain column A after click-and-hold release");
    }
    @Test
    public void demo_dragByOffset() {
        driver.get("https://the-internet.herokuapp.com/drag_and_drop");
        WebElement source = driver.findElement(By.id("column-a"));

        // Drag the element by an offset (e.g., 100px right, 0px down)
        actions.clickAndHold(source)
               .moveByOffset(100, 0)
               .pause(Duration.ofSeconds(2))
               .release()
               .perform();

        // Verify that the element has moved
        String sourceText = source.getText();
        System.out.println("After drag by offset, source contains: " + sourceText);

        Assert.assertTrue(sourceText.contains("A"),
                "Source should still contain column A after drag by offset");
    }

}
