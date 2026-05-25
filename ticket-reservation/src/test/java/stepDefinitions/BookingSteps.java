package stepDefinitions;

import io.cucumber.java.en.*;
import org.testng.Assert;

public class BookingSteps {
    private String passengerType;
    private int age;
    private String paymentStatus;
    private String result;

    @Given("booking is started")
    public void booking_is_started() {
        System.out.println("Booking process initiated...");
    }

    @When("passenger type is {string}")
    public void passenger_type_is(String type) {
        this.passengerType = type.toLowerCase();
    }

    @When("passenger age is {int}")
    public void passenger_age_is(Integer age) {
        this.age = age;
    }

    @When("payment status is {string}")
    public void payment_status_is(String status) {
        this.paymentStatus = status.toLowerCase();
    }

    @Then("booking is allowed")
    public void booking_is_allowed() {
        if (passengerType.equals("adult") && age >= 18 && paymentStatus.equals("success")) {
            result = "Booking allowed";
        } else {
            result = "Booking denied";
        }
        Assert.assertEquals(result, "Booking allowed");
    }

    @Then("booking is allowed only if accompanied by an adult")
    public void booking_is_allowed_only_if_accompanied_by_an_adult() {
        if (passengerType.equals("child") && age < 18) {
            result = "Booking allowed only with adult";
        }
        Assert.assertEquals(result, "Booking allowed only with adult");
    }

    @Then("booking is denied due to payment failure")
    public void booking_is_denied_due_to_payment_failure() {
        if (paymentStatus.equals("failed")) {
            result = "Booking denied due to payment failure";
        }
        Assert.assertEquals(result, "Booking denied due to payment failure");
    }
}
