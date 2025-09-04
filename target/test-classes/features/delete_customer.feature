Feature: Delete Customer

  Scenario Outline: Delete an existing customer
    Given I am logged into the Bank Project
    When I navigate to the Delete Customer page
    And I enter the customer ID "<customerId>"
    And I confirm the deletion
    Then The customer should be deleted successfully

  Examples:
    | customerId |
    | 12345      |
