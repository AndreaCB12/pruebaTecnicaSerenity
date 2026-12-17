@regression @negativeCheckout
Feature: Negative checkout validation

  Background:
    Given the user is on the SauceDemo login page

  Scenario Outline: Validate required checkout fields
    When logs in using external test data "<id>"
    And sorts products by price from low to high
    And adds Sauce Labs Backpack and Sauce Labs Bike Light to the cart
    And opens the shopping cart
    Then the two added products should be displayed
    And the cart counter should show 2 items
    When fills out the checkout form using external test data "<id>"
    Then the checkout error message should be "<message>"

    Examples:
      | id         | message                         |
      | purchase03 | Error: First Name is required   |
      | purchase04 | Error: Last Name is required    |
      | purchase05 | Error: Postal Code is required  |
