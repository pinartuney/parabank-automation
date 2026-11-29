@smoke
Feature: User registration

  Scenario: New user registers successfully
    Given the user is on the registration page
    When the user registers with a new unique username
    Then  the welcome message contains the username

