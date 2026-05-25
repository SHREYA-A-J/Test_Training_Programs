Feature: Login functionality

  Background:
    Given user launches the application

  Scenario: Successful login with valid credentials
    When user enters username "Admin"
    And user enters password "admin123"
    And user clicks login button
    Then user should see dashboard

  Scenario: Unsuccessful login with invalid credentials
    When user enters username "Admin"
    And user enters password "wrongpass"
    And user clicks login button
    Then user should not see dashboard
