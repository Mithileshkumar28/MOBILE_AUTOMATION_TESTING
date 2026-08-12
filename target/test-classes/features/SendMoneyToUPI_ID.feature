Feature: Send Money To UPI ID

  Scenario: User sends money using UPI ID
    Given user taps on To UPI ID button
    And user verifies Send money using UPI ID screen
    When user enters UPI ID "7380702600@pytes"
    And user taps on Confirm button
    And user taps on Pay button
    And user enters amount "1"
    And user taps on Pay button
    And user enters UPI PIN
    And user clicks on submit button
    Then money should be transferred successfully
    And user navigates back from success page
