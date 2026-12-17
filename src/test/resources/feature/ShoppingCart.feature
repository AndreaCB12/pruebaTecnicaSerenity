@regression
Feature: Shopping cart and product total

  Background:
    Given the user is on the SauceDemo login page

  @cart
  Scenario Outline: Add two products and validate the subtotal
    When logs in using external test data "<id>"
    And sorts products by price from low to high
    And adds Sauce Labs Backpack and Sauce Labs Bike Light to the cart
    And opens the shopping cart
    Then the two added products should be displayed
    And the cart counter should show 2 items
    And the subtotal should equal the sum of the product prices

    Examples:
      | id        |
      | purchase01 |
      | purchase02 |
