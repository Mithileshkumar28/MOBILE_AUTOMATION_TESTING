Feature: Sidebar Navigation Feature

  Scenario: Verify ImageView and QR Code functionality
    When user clicks on ImageView1
    Then ImageView1 should be displayed
    And user clicks on QR code button
    Then QR code image should be displayed
    And user clicks on ImageView2

  Scenario: Verify UPI Automatic Payments screen
    Given user is on UPI Automatic Payments screen
    Then UPI Automatic Payments text should be displayed

  Scenario: Verify My Mandates navigation
    When user clicks on My Mandates button
    Then user should see My Mandates screen

  Scenario: Verify payment tabs sequence
    When user clicks Request, Active and History tabs
    Then user should be navigated back to previous screen

  Scenario: Verify Scan and Setup New mandate
    When user clicks on Scan and Setup New button
    Then Scan Any QR Code screen should be displayed
    Then user clicks on flash light
    When user clicks on ImageView3 icon

  Scenario: Verify FAQ button and open Privacy Policy
    Then FREQUENTLY ASKED QUESTIONS button should be displayed
    When user clicks on Privacy Policy button
    When user clicks on image icon4
    When user taps on Settings button
    And user taps on Forgot PIN option
    Then verify text "Enter last 4 digits of Aadhaar number" is displayed
    When user enters last 4 digits in input text field
    And user taps on Lock Your Account button
    When user taps on "Lock account until your next unlock" radio button

  Scenario: Verify close account and UPI disable flow

    When user taps on Close Account button
    And user selects reason "Unhappy with service provided"
    Then verify Close Account button is displayed
    When user taps on Blocked Contacts button
    And user taps on Disable UPI Account option
#    Then verify "Do you want to disable UPI account?" text is displayed
    When user taps on No button
    And user taps on DOES AND DOES NOT option
    When user taps on Wallet Settings option
    When user taps on My Nominee UPI ID option
    Then user enters UPI ID "7380702600@ptyes"
    When user taps on close cross button
    When user taps on imageView5
    When user taps on Change language button
    When user selects Hindi language
    When user clicks on लागू करें button
    When user click on image view 7
    When user click on change language 2
    When user select english language




