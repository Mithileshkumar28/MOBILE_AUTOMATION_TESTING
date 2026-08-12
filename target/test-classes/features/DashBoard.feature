Feature: Dashboard actions

  Scenario: Validate Dashboard buttons are visible and clickable
    Then Add or Withdraw Money button should be displayed
    Then Send Money button should be displayed
    Then Profile Icon should be displayed
    When the user clicks Add or Withdraw Money button
    And user clicks on back button from add money page
    When the user clicks Send Money button
    When the user clicks Profile Icon
