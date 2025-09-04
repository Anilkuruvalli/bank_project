Feature: Delete Account

  Scenario Outline: Delete an existing account
    Given I am logged into the Bank Project
    When I navigate to the Delete Account page
   	And I enter account ID "<accountId>" for deletion
    And I confirm the account deletion
    Then The account should be deleted successfully

  Examples:
    | accountId |
    | 54321     |
