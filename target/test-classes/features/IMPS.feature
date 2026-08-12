Feature: Add Beneficiary and IMPS Payment

  @IMPS
  Scenario: Send money through IMPS to existing beneficiary
    When user clicks on IMPS To Beneficiary button
    And user selects already added beneficiary
    And user enters amount
    And user clicks on IMPS Info icon
    Then user verifies IMPS info message
    And user clicks on IMPS edit button
    And user clicks on IMPS radio button
    And user clicks on IMPS Pay button
    Then user verifies confirm your transaction details
    And user clicks on IMPS Submit button
    And user clicks on cancel button
    And user clicks on back button from Pay Beneficiary page

  @AddBeneficiaryMobile
  Scenario: Add a beneficiary through Mobile Number
    When user clicks on add new button
    Then user selects mobile number radio button
    And user clicks on proceed button
    And user enters mobile number "9219329218"
    And user enters receiver name "Chandan"
    Then user verifies Max: ₹2 Lacs
    And user clicks on Add Beneficiary
    And user clicks on back button

  @AddBeneficiaryUPI
  Scenario: Add a beneficiary through UPI ID
    When user clicks on add new button2
    Then user selects UPI ID radio button
    And user clicks on proceed button2
    Then user verifies Add Beneficiary through text
    And user enters the UPI ID "7380702600@ptyes"
    Then user verifies Max amount ₹2 Lacs
    And user clicks on back button from My Beneficiary page
    And user clicks on back button from Add Beneficiary through Bank Account page
    Then user should see the SpicePay logo on the IMPS page


