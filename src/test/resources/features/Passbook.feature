Feature: Full Passbook Transaction Verification

  @Passbook @Regression
  Scenario: Verify full transaction details for the latest transaction
    When the user clicks on the Passbook icon
    Then the Passbook screen should be displayed
    When the user opens the filter options
    And the user selects the Success filter
    And the user applies the filter
    And the user selects the first transaction
    Then the Payment Initiated label should be displayed with a valid timestamp
    And the Money Debited label should be displayed with a valid timestamp
    And the Money Sent label should be displayed with a valid timestamp
    And the customer mobile number should be displayed with valid data
    And the transaction ID should be displayed with valid data
    And the payment success label should be visible
    Then the previous screen should be displayed
    And user click on the passbook details back button
    Then the user should see the SpicePay logo

