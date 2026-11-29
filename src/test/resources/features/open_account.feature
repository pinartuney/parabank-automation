@smoke
Feature:Open a new account

  Background:
    Given the user is on the registration page
    When the user registers with a new unique username
    Then the welcome message contains the username

    Scenario: Registered user opens a savings account
      When the user opens a new "SAVINGS" account
      Then a new account number is displayed
