Feature: Add Money Functionality

  Scenario: Add money using Net Banking
    When the user taps on Add or Withdraw Money
    And the user enters amount "1"
    Then the amount is verified
    When the user taps on Proceed to add
    Then payment methods should be displayed
    When the user selects Net Banking
    When the user selects Net Banking Again
    When the user taps the Back button on the Total Payment page
    And the user taps the Cards Credit Debit button
    Then the user enters the Card number "8762379338"
    Then the user clicks on the Back button on the Credit and Debit Card page
    And user clicks on sidebar back button
    And user clicks on Yes Cancel button
    And user clicks on choose payment method cross button
    And user clicks on Back button from amount screen


