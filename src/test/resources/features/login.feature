Feature: SpicePay Login Flow

  Scenario: Verify complete onboarding and login process
    When user selects English Hello language
    And user clicks Continue button
    And user clicks Get Started button
    When the user taps Allow All Access
#    And the user taps Allow Permission button
#    And user allows all access permissions
    And user selects mobile number option
    When the user enters MPIN "1234"
    And user clicks submit button
    When the user taps on the Update App button
    When the user updates the app on the Play Store
    When the user taps on the Open button
    And user selects SIM to link the mobile number
    When the user taps on Select Link Your Mobile Number
    When the user enters the MPIN again as "2600"
    When the user taps the Submit button again
    Then home page should be displayed

