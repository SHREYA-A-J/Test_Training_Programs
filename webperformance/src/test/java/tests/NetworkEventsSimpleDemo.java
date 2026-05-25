package tests;

import java.time.Duration;
import java.util.Optional;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.HasDevTools;
import org.openqa.selenium.devtools.v141.network.Network;

public class NetworkEventsSimpleDemo {

    public static void main(String[] args) throws InterruptedException {

        ChromeDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            // Create DevTools session
            DevTools devTools = ((HasDevTools) driver).getDevTools();
            devTools.createSession();

            // Enable Network tracking
            devTools.send(Network.enable(
                    Optional.empty(),
                    Optional.empty(),
                    Optional.empty(),
                    Optional.empty(),
                    Optional.empty()
            ));
            // Listen to request event
            devTools.addListener(Network.requestWillBeSent(), request -> {
                System.out.println("REQUEST URL  : " + request.getRequest().getUrl());
                System.out.println("REQUEST TYPE : " + request.getRequest().getMethod());
                System.out.println("------------------------------------");
            });

            // Listen to response event
            devTools.addListener(Network.responseReceived(), response -> {
                System.out.println("RESPONSE URL : " + response.getResponse().getUrl());
                System.out.println("STATUS CODE  : " + response.getResponse().getStatus());
                System.out.println("====================================");
            });

            // Open website
            driver.get("https://the-internet.herokuapp.com/login");

            Thread.sleep(5000);

        } finally {
            //driver.quit();
        }
    }
}

