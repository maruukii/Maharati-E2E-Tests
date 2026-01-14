@EventCreationTests
Feature: Event Creation

  Background:
    Given the user is on the login page
    When the user enters a username as "20526895"
    And the user enters a password as "mohamed1234"
    And clicks on the login button
    Then the user should see a successful login message

  @ValidCreation
  Scenario Outline: Successful Event Creation
    When the user is on the Event Manager page
    And the user clicks on a specific data in the calendar as "<date>"
    And the user sees the event creation modal
    And the user enters the event title as "<title>"
    And the user enters the event description as "<description>"
    And the user selects the category as "<category>"
    And the user selects the event start time as "<start_time>"
    And the user selects the event end time as "<end_time>"
    And the user clicks on the create button
    Then the user should see a successful event creation toast

    Examples:
      | date       | title       | description    | category      | start_time | end_time |
      | 2025-01-06 | slm alaykom | labessssss!!!! | Daily Meeting |    12:15:p |   2:45:p |
      |            | slm alaykom | labessssss!!!! | Daily Meeting |    12:15:p |   2:45:p |

  @InvalidCreation
  Scenario Outline: Failed Event Creation
    When the user is on the Event Manager page
    And the user clicks on a specific data in the calendar as "<date>"
    And the user sees the event creation modal
    And the user enters the event title as "<title>"
    And the user enters the event description as "<description>"
    And the user selects the category as "<category>"
    And the user selects the event start time as "<start_time>"
    And the user selects the event end time as "<end_time>"
    And the user clicks on the create button
    Then the user should see error message

    Examples:
      | date       | title | description    | category      | start_time | end_time |
      | 2025-01-07 |       | labessssss!!!! | Daily Meeting |    12:15:p |   2:45:p |
      | 2025-01-08 |       |                |               |            |          |
