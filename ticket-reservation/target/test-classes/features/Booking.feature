Feature: Ticket Booking

  Rule: Passenger eligibility and payment validation

  Scenario: Adult passenger booking
    Given booking is started
    When passenger type is "adult"
    And passenger age is 25
    And payment status is "success"
    Then booking is allowed

  Scenario: Child passenger booking
    Given booking is started
    When passenger type is "child"
    And passenger age is 10
    Then booking is allowed only if accompanied by an adult

  Scenario: Payment failure
    Given booking is started
    When passenger type is "adult"
    And passenger age is 30
    And payment status is "failed"
    Then booking is denied due to payment failure
