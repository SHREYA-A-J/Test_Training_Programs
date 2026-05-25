package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.NetworkInterceptor;
import org.openqa.selenium.remote.http.Filter;
import org.openqa.selenium.remote.http.HttpMethod;
import org.openqa.selenium.remote.http.HttpRequest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class NetworkInterceptorDemo {

    public static void main(String[] args) {

        ChromeDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            try (NetworkInterceptor ignored =
                    new NetworkInterceptor(
                            driver,
                            (Filter) next -> req -> {
                                if (req.getUri().contains("one.js")) {
                                    System.out.println("Original request : " + req.getUri());

                                    req = new HttpRequest(
                                            HttpMethod.GET,
                                            req.getUri().replace("one.js", "two.js"));

                                    System.out.println("Changed request  : " + req.getUri());
                                }

                                return next.execute(req);
                            })) {

                driver.get("https://www.selenium.dev/selenium/web/devToolsRequestInterceptionTest.html");
                driver.findElement(By.tagName("button")).click();

                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait.until(ExpectedConditions.textToBe(By.id("result"), "two"));

                System.out.println("Page Result = " + driver.findElement(By.id("result")).getText());
            }

        } finally {
            driver.quit();
        }
    }
}
