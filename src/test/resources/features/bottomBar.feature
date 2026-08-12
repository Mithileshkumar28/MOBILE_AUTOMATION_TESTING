Feature: Scan and Pay bottom bar and Passbook Operations

#  Background:
#    Given the user is logged into the SpicePay application

  @ScanPay
  Scenario: User performs Scan and Pay using QR code
    When the user taps on My Card button
    And the user clicks on Show My QR
    And the user verifies the QR image is visible
    When the user clicks on the Back button on the QR Image page
    When the user clicks on the Mobile Number text field
    When the user enters mobile number "7380702600"
    When the user clicks on Pay button
    When the user enters amount "1"
    When the user clicks on the Pay button to proceed with the transaction
    When the user enters the PIN 2600
    Then the user clicks on the Submit button
    Then the user should see the Money Transferred Successfully message
    Then the user clicks on Back button from Money Transferred Successfully page












 #    And the user taps on Scan and Pay button
#    And the user allows the camera permission if displayed
#    And the user uploads a QR code file
#    And the user enters amount in Scan & Pay input field
#    And the user taps on Pay button
#    And the user enters the PIN as "1234"
#    Then the user should see Money Transferred Successfully message
#    And the user taps the back button

#  @PassbookFilter
#  Scenario: User checks Passbook and applies filters
#    When the user taps on Passbook button
#    And the user taps on Filter Status button
#    And the user selects Success status filter
#    And the user applies the filter
#    Then the user taps the Passbook back button
#
#  @ShopDetails
#  Scenario: User checks Shop Details
#    When the user taps on Shop Image button
#    Then the user should see Shop Details not found message
