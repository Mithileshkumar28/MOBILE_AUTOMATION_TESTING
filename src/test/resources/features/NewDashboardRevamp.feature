Feature: Wallet Functionality

  Scenario: User interacts with wallet options
    Given the user is on the Wallet page
    When the user clicks on hide show balance
    And the user clicks on Add or Withdraw Money
    And the user navigates back from Add Money
    When the user scrolls up the page
    When the user clicks on View All
    And the user navigates back from View All
    When the user clicks on To Mobile button
    And the user navigates back from Send Money section
    When the user clicks on Language Change button
    And the user selects Hindi UPI ID
    And the user navigates back from Change Language
    Then the user clicks on Profile icon
    And user clicks on change language button
    And user clicks on English Hello option
    And user clicks on Apply button
    And user clicks on profile icon 2
    And user clicks on Need Help button

