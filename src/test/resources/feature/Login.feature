Feature: Successful and rejected login in SauceDemo

  Background:
    Given the user is on the SauceDemo login page

  @smoke @regression
  Scenario Outline: Successful login with valid credentials
    When the user logs in with username "<username>" and password "<password>"
    Then the products page should display the title "<title>"

    Examples:
      | username      | password     | title    |
      | standard_user | secret_sauce | Products |

  @regression
  Scenario Outline: Rejected login with invalid credentials
    When the user logs in with username "<username>" and password "<password>"
    Then the login error message should be "<message>"

    Examples:
      | username      | password         | message                                                                    |
      | standard_user | secret_sauce 1   | Epic sadface: Username and password do not match any user in this service |
