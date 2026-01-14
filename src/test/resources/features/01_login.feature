@LoginTests
Feature: Authentication

  @ValidCredentials
  Scenario Outline: Successful login
    Given the user is on the login page
    When the user enters a username as "<username>"
    And the user enters a password as "<password>"
    And clicks on the login button
    Then the user should see a successful login message

    Examples:
      | username | password    |
      | 20526895 | mohamed1234 |
      | 12345678 | wrongpass   |

  @InvalidCredentials
  Scenario Outline: Failed login
    Given the user is on the login page
    When the user enters a username as "<username>"
    And the user enters a password as "<password>"
    And clicks on the login button
    Then the user should see a login failure message

    Examples:
      | username               | password   |
      | invaliduser@gmeail.com | wrongpass  |
      |               00000000 | adminadmin |
# Feature: Login Functionality
#   @runValidLoginAsAdmin
#   Scenario: Login with Valid Credentials
#     Given the user is on the login page
#     When the user enters a username
#     And the user enters a password
#     And clicks on the login button
#     Then the user should see a successful login message
