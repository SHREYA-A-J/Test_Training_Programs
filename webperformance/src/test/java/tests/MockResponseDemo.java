package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.NetworkInterceptor;
import org.openqa.selenium.remote.http.Contents;
import org.openqa.selenium.remote.http.HttpResponse;
import org.openqa.selenium.remote.http.Route;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MockResponseDemo {

    public static void main(String[] args) {

        ChromeDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            try (NetworkInterceptor ignored =
                    new NetworkInterceptor(
                            driver,
                            Route.matching(req -> req.getUri().contains("blank.html"))
                                    .to(() -> req -> new HttpResponse()
                                            .setStatus(200)
                                            .addHeader("Content-Type", "text/html; charset=utf-8")
                                            .setContent(Contents.utf8String(
                                                    "<html><body>"
                                                  + "<h1 id='message'>Hello Freshers</h1>"
                                                  + "<p>This page was not received from real server response.</p>"
                                                  + "<p>This was mocked by Selenium NetworkInterceptor.</p>"
                                                  + "</body></html>"))))) {

                driver.get("https://www.selenium.dev/selenium/web/blank.html");

                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("message")));

                System.out.println("Mocked heading = "
                        + driver.findElement(By.id("message")).getText());
            }

        } finally {
            driver.quit();
        }
    }
}
