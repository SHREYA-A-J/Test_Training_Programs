Feature: Login feature 

 

  To verify login functionality 

  As a user 

  I want to test valid and invalid login 

 

  @smoke @login 

  Scenario: Valid login 

    Given user is on the login page 

    When user enters valid username and password 

    And user clicks the login button 

    Then user should see the secure area message 

 

  @regression @login 

  Scenario: Invalid login 

    Given user is on the login page 

    When user enters invalid username and invalid password 

    And user clicks the login button 

    Then user should see an error message 