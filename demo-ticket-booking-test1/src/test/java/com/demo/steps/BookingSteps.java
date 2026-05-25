package com.demo.steps;
 
import org.testng.Assert;

import com.demo.model.PassengerType;

import io.cucumber.java.ParameterType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
 
public class BookingSteps {
 
    private boolean bookingStarted;
    private PassengerType passengerType;
    private int age;
    private boolean bookingAllowed;
 
    @Given("booking is started")
    public void booking_is_started() {
        startBooking();
    }
 
    // -------- TRANSFORM --------
    // Converts "adult", "child", "senior" from feature file
    // directly into PassengerType enum object
    @ParameterType("adult|child|senior")
    public PassengerType passengerType(String type) {
        return PassengerType.valueOf(type.toUpperCase());
    }
 
    @When("passenger type is {passengerType}")
    public void passenger_type_is(PassengerType type) {
        choosePassengerType(type);
    }
 
    @When("passenger age is {int}")
    public void passenger_age_is(int passengerAge) {
        enterAge(passengerAge);
    }
 
    // -------- NESTING IDEA --------
    // One high-level step internally uses smaller helper methods
    @When("user enters passenger details {passengerType} and {int}")
    public void user_enters_passenger_details(PassengerType type, int passengerAge) {
        choosePassengerType(type);
        enterAge(passengerAge);
    }
 
    @Then("booking should be allowed")
    public void booking_should_be_allowed() {
        validateBooking();
        Assert.assertTrue(bookingAllowed, "Booking should be allowed");
    }
 
    // ---------------------------
    // Helper methods
    // ---------------------------
 
    private void startBooking() {
        bookingStarted = true;
        System.out.println("Booking started");
    }
 
    private void choosePassengerType(PassengerType type) {
        this.passengerType = type;
        System.out.println("Passenger type selected: " + type);
    }
 
    private void enterAge(int passengerAge) {
        this.age = passengerAge;
        System.out.println("Passenger age entered: " + age);
    }
 
    private void validateBooking() {
        if (!bookingStarted) {
            bookingAllowed = false;
            return;
        }
 
        switch (passengerType) {
            case ADULT:
                bookingAllowed = age >= 18;
                break;
            case CHILD:
                bookingAllowed = age < 18;
                break;
            case SENIOR:
                bookingAllowed = age >= 60;
                break;
            default:
                bookingAllowed = false;
        }
 
        System.out.println("Booking allowed: " + bookingAllowed);
    }
}