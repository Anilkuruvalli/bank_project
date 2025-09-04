Feature: Edit Customer

  Scenario Outline: Update an existing customer
    Given I am logged into the Bank Project
    When I navigate to the Edit Customer page
    And I enter customer ID "<customerId>" for editing
    And I update the address to "<newAddress>"
    And I submit the changes
    Then The customer details should be updated successfully

  Examples:
    | customerId | newAddress   |
    | 12345      | New Street 55 |
