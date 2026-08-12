Feature: Withdraw Money Flow

  Scenario: Verify Withdraw Money end-to-end flow
    When user clicks on Add or Withdraw Money
    And user clicks Withdraw Money button
    And user clicks Withdraw Cash button
    And user enters withdraw amount "100"
    And monthly cash withdrawal limit is displayed
    And generate QR for entered rupees is displayed
    Then user closes the amount field page
    When user clicks on help icon
    And user verifies the Having Issues button
    When user clicks on back button from help page
    Then user navigates back from Withdraw Money page
