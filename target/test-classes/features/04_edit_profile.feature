@ProfileEditTests
Feature: Profile Edit

  Background:
    Given the user is on the login page
    When the user enters a username as "20526895"
    And the user enters a password as "mohamed1234"
    And clicks on the login button
    Then the user should see a successful login message

  @ValidEdit
  Scenario Outline: Successful Profile Edit
    When the user is on the Profile Edit page
    And the user edits the first name as "<first_name>"
    And the user edits the last name as "<last_name>"
    And the user edits the phone number as "<phone_number>"
    And the user selects the gender as "<gender>"
    And the users should see the profile picture changes as "<gender>" photo
    And the user edits the email as "<email>"
    And the user clicks on the save profile button
    Then the user should see a successful profile edit toast

    Examples:
      | first_name   | last_name | phone_number | gender | email                      |
      | mohamed hedi | maruukii  |     20526895 | female | mohamedmagherbi9@gmail.com |
      |              |           |              |        | mohamedmagherbi            |

  @InvalidEdit
  Scenario Outline: Failed Profile Edit
    When the user is on the Profile Edit page
    And the user edits the first name as "<first_name>"
    And the user edits the last name as "<last_name>"
    And the user edits the phone number as "<phone_number>"
    And the user selects the gender as "<gender>"
    And the users should see the profile picture changes as "<gender>" photo
    And the user edits the email as "<email>"
    And the user clicks on the save profile button
    Then the user should see some error messages

    Examples:
      | first_name | last_name | phone_number | gender | email                    |
      |            |           |     20526874 |        |                          |
      |            |           |              |        | mohamedmagherbi9@gil.com |
      |            |           |     20526874 |        | mohamedmagherbi9@gil.com |
