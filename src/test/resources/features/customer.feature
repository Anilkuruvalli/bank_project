Feature: Add New Customer

  Scenario Outline: Create a new customer in Bank Project
    Given I am logged into the Bank Project
    When I navigate to the New Customer page
    And I enter customer details:
      | name   | gender | dob        | address     | city     | state   | pin     | mobile     | email             |
      | <name> | <gender> | <dob>   | <address>   | <city>   | <state> | <pin>   | <mobile>   | <email>           |
    And I submit the customer form
    Then The customer should be created successfully

  Examples:
    | name     | gender | dob        | address     | city    | state    | pin     | mobile      | email              |
    | panda | male   | 1995-05-15 | 123 Street  | Bengaluru  | Karnataka | 560096 | 9876543210 | panda@test.com |
