@regression
Feature: Product sorting

  Scenario Outline: Sort products by price from low to high
    Given the user is on the SauceDemo login page
    When the user logs in with username "<username>" and password "<password>"
    And sorts products by price from low to high
    Then products should be displayed in ascending price order

    Examples:
      | username      | password     |
      | standard_user | secret_sauce |
