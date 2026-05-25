package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BookingPage {
    WebDriver driver;

    // Locators
    private By passengerTypeDropdown = By.id("passengerType");
    private By ageInput = By.id("age");
    private By paymentStatusDropdown = By.id("paymentStatus");
    private By bookButton = By.id("bookTicket");
    private By resultMessage = By.id("result");

    // Constructor
    public BookingPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void selectPassengerType(String type) {
        driver.findElement(passengerTypeDropdown).sendKeys(type);
    }

    public void enterAge(String age) {
        driver.findElement(ageInput).sendKeys(age);
    }

    public void selectPaymentStatus(String status) {
        driver.findElement(paymentStatusDropdown).sendKeys(status);
    }

    public void clickBookButton() {
        driver.findElement(bookButton).click();
    }

    public String getResultMessage() {
        return driver.findElement(resultMessage).getText();
    }
}
