@LogoutTests
Feature: User Logout

  Background:
    Given the user is on the login page
    When the user enters a username as "20526895"
    And the user enters a password as "mohamed1234"
    And clicks on the login button
    Then the user should see a successful login message

  @ValidLogout
  Scenario Outline: Logout
    When the user clicks the logout button
    Then the user should see a successful logout message
