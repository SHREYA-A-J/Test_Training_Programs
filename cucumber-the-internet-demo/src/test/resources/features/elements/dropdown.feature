Feature: Dropdown feature 

 

  To verify dropdown functionality 

  As a user 

  I want to select values from dropdown 

 

  @smoke @dropdown 

  Scenario: Select Option 1 

    Given user is on the dropdown page 

    When user selects "Option 1" from the dropdown 

    Then selected option should be "Option 1" 

 

  @regression @dropdown 

  Scenario: Select Option 2 

    Given user is on the dropdown page 

    When user selects "Option 2" from the dropdown 

    Then selected option should be "Option 2" 