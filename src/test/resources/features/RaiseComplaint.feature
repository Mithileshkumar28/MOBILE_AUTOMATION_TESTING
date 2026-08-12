Feature: Passbook Complaint Flow


  @PassbookComplaint
  Scenario: Validate Passbook → Transaction → Raise Dispute flow
    When user clicks on Passbook icon
    And user selects the first successful transaction
    Then user verifies Payment Successful message is displayed
    When user swipes up on the screen
    And user clicks on Having Issues icon
    Then user verifies Need Help header is displayed
    When user selects a complaint reason
    And user clicks Raise Dispute button
    Then user verifies dispute raised toast message
    And user clicks Okay button
    Then user verifies complaint status is raised

  @ViewAllTickets
  Scenario: Validate View All Tickets navigation
    When user clicks on Passbook icon
    And user clicks on View All Tickets
    Then user verifies Need Help header is displayed
    When user clicks on Back button
    Then user verifies user navigates back to Passbook screen





#Feature: Raise Complaint from Passbook transactions
#
#  Scenario: Raise a new complaint from a successful transaction
##    Given user is on the Passbook screen
#    When user clicks on the Passbook icon
#    And user selects the first transaction
#    Then transaction should be successful
#    And user clicks on "Having Issues?" icon
#    And the user clicks on View All Tickets
#    Then user back from view all tickets page
#    Then user verifies the Need Help header is displayed
#    And user selects complaint reason "I did not do this transaction"
#    And user clicks on Raise Dispute button
#    And user clicks on Okay button
##    Then complaint should be raised successfully
