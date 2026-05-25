package tests;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;

public class PagePerformanceDemo {

    @SuppressWarnings("unchecked")
    public static void main(String[] args) {

        ChromeDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            driver.get("https://the-internet.herokuapp.com/login");

            JavascriptExecutor js = (JavascriptExecutor) driver;

            Map<String, Object> navigationData =
                    (Map<String, Object>) js.executeScript(
                            "return performance.getEntriesByType('navigation')[0].toJSON();");

            System.out.println("=== PAGE PERFORMANCE ===");
            System.out.println("Page URL              : " + navigationData.get("name"));
            System.out.println("Total Load Time (ms)  : " + navigationData.get("duration"));
            System.out.println("DOM Content Loaded(ms): " + navigationData.get("domContentLoadedEventEnd"));
            System.out.println("Load Event End (ms)   : " + navigationData.get("loadEventEnd"));

            List<Map<String, Object>> resources =
                    (List<Map<String, Object>>) js.executeScript(
                            "return performance.getEntriesByType('resource')"
                          + ".slice(0,5)"
                          + ".map(r => ({"
                          + " name: r.name,"
                          + " initiatorType: r.initiatorType,"
                          + " duration: Math.round(r.duration)"
                          + "}));");

            System.out.println("\n=== TOP RESOURCES ===");
            for (Map<String, Object> resource : resources) {
                System.out.println("Resource     : " + resource.get("name"));
                System.out.println("Type         : " + resource.get("initiatorType"));
                System.out.println("Duration(ms) : " + resource.get("duration"));
                System.out.println("------------------------------------");
            }

        } finally {
            driver.quit();
        }
    }
}
