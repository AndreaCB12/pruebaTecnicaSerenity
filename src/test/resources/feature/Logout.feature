@regression
Feature: Successful logout

  Background:
    Given the user is on the SauceDemo login page

  Scenario: Successful logout
    When logs in using external test data "purchase01"
    And selects the logout option
    Then the login page should be displayed again
