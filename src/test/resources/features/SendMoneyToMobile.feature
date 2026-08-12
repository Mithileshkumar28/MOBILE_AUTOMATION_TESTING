Feature: Send Money To Mobile

  Scenario: Successfully send money to a mobile number
    Given user clicks on To Mobile button
    When user enters the mobile number "7380702600"
    And user clicks on Pay button
    And user enters amount "1" in amount field
    Then user click on Pay button
    And user enters PIN 2600
    And user clicks on Submit button on send money To Mobile
    Then money transferred successfully page should be displayed
    And user clicks on Back button from success screen
    And user clicks closes the feedback popup
