package tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class tablegainersassert {

    @Test
    public void testLosersTable() {
        String company = "TCM"; // company to search
        String url = "https://money.rediff.com/losers/bse/daily/groupall";

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get(url);

        List<WebElement> names = driver.findElements(By.xpath("//table[@class='dataTable']/tbody/tr/td[1]"));
        List<WebElement> prices = driver.findElements(By.xpath("//table[@class='dataTable']/tbody/tr/td[4]"));

        boolean companyFound = false;
        String capturedPrice = "";

        for (int i = 0; i < names.size(); i++) {
            String actualName = names.get(i).getText().trim();
            if (actualName.contains(company)) {   // flexible match
                companyFound = true;
                capturedPrice = prices.get(i).getText().trim();
                System.out.println("Company found: " + actualName);
                System.out.println("Current value: " + capturedPrice);
                break;
            }
        }

        // Print true/false result
        System.out.println("Is company present? " + companyFound);

        // Assertions
        Assert.assertTrue(companyFound, "Company " + company + " not found in losers list today");
        if (companyFound) {
            Assert.assertFalse(capturedPrice.isEmpty(), "Price for " + company + " is not captured");
        }

        driver.quit();
    }
}
