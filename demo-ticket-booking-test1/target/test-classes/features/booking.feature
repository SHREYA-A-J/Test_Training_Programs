Feature: Ticket Booking

 Scenario: Booking with separate small steps
    Given booking is started
    When passenger type is adult
    And passenger age is 25
    Then booking should be allowed
    
  Scenario: Booking with one combined high-level step
     Given booking is started 
     When user enters passenger details child and 10
     Then booking should be allowed