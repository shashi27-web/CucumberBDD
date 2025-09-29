

Feature: Hooks in cucumber

  Scenario: Add new customer
    Given User is on add customer page
    When  User fills the customer details
    Then customer is added

  Scenario: Edit customer
    Given User is on edit customer page
    When  User edited the customer details
    Then customer is updated

  Scenario: delete customer
    Given User is on delete customer page
    When  User delete the customer details
    Then customer is deleted