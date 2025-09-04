Feature: New Account

  Scenario Outline: Create a new account for an existing customer
    Given I am logged into the Bank Project
    When I navigate to the New Account page
    And I enter customer ID "<customerId>" for new account
    And I select account type "<accountType>"
    And I enter initial deposit "<deposit>"
    And I submit the new account form
    Then The account should be created successfully

  Examples:
    | customerId | accountType | deposit |
    | 12345      | Savings     | 5000    |
    | 12345      | Current     | 10000   |
