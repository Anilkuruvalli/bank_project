Feature: Bank Project Login

  Scenario Outline: User logs into Bank Project with valid credentials
    Given I am on the Bank login page
    When I enter username "<username>" and password "<password>"
    And I click the login button
    Then I should be logged in successfully

  Examples:
    | username   | password |
    | mngr632644 | UbysAqu  |
