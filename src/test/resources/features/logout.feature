Feature: Logout

  Scenario: Logout from the Bank Project
    Given I am logged into the Bank Project
    When I click the Logout link
    Then I should be logged out successfully
