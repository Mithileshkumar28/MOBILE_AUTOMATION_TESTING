Feature: Send Money Functionality

  # =====================================================================
  #                       SEND MONEY → TO BANK ACCOUNT
  # =====================================================================
  Scenario: User sends money to a bank account
    Given user selects To Bank Account option
    When user enters bank account number
    And user re-enters bank account number
    And user enters IFSC code
    And user enters recipient name
    And user hides the keyboard
    And user clicks on Send Money button
    And user enters transfer amount
    And user clicks Pay button
    When user clicks on Password field
    When user clicks on Submit button
    Then success message should be displayed
    And user clicks back button from Money Transferred Successfully page
    And user closes the feedback popup
