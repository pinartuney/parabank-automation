@regression
Feature: Transfer funds

    Background:
      Given the user is on the registration page
      When the user registers with a new unique username
      Then the welcome message contains the username

      Scenario Outline:
        Given the user opens a new "SAVINGS" account
        And the user notes the balances of both accounts
        When the user transfers "<amount>" from the first account to the second account
        Then the first account balance decreased by "<amount>"
        And the second account balance increased by "<amount>"
        Examples:
          | amount  |
          | 10      |
          | 50      |
          | 250     |


