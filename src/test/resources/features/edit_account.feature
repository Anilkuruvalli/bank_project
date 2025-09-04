Feature: Edit Account

  Scenario Outline: Update account type for an existing account
    Given I am logged into the Bank Project
    When I navigate to the Edit Account page
    And I enter account ID "<accountId>" for editing
    And I change the account type to "<newType>"
    And I submit the account update
    Then The account details should be updated successfully

  Examples:
    | accountId | newType  |
    | 54321     | Savings  |
    | 54321     | Current  |
