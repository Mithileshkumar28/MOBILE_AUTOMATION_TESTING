package com.spicepay.stepdefinitions;

import com.spicepay.pages.RaiseComplaintPage;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class RaiseComplaintSteps {

    private final RaiseComplaintPage raiseComplaintPage;
    private final TestContext context;

    public RaiseComplaintSteps() {
        this.context = TestContext.getInstance();
        this.raiseComplaintPage = context.getRaiseComplaintPage();  // ← FIXED
    }


    // =================================================MAIN PASSBOOK FLOW===========================================================

    @When("user clicks on Passbook icon")
    public void user_clicks_passbook_icon() {
        raiseComplaintPage.clickPassbookImage();
    }

    @When("user selects the first successful transaction")
    public void user_selects_first_transaction() {
        raiseComplaintPage.clickFirstTransaction();
    }

    @Then("user verifies Payment Successful message is displayed")
    public void user_verifies_payment_success() {
        Assert.assertTrue(raiseComplaintPage.isPaymentSuccessMessageDisplayed(),"Payment Successful label is NOT displayed");
    }

    @When("user swipes up on the screen")
    public void user_swipes_up() {
        raiseComplaintPage.swipeUp();
    }

    @When("user clicks on Having Issues icon")
    public void user_clicks_having_issues() {
        raiseComplaintPage.clickHavingIssuesIcon();
    }

    @Then("user verifies Need Help header is displayed")
    public void user_verifies_need_help_header() {
        Assert.assertTrue(raiseComplaintPage.isHeaderDisplayed(),"Need Help header is NOT displayed");
    }

    @When("user selects a complaint reason")
    public void userSelectsAComplaintReason(String reason) {
        raiseComplaintPage.selectReason(reason);
    }

    @When("user clicks Raise Dispute button")
    public void user_clicks_raise_dispute() {
        raiseComplaintPage.clickDisputeOkayButton();
    }

    @Then("user verifies dispute raised toast message")
    public void user_verifies_dispute_raised() {
        Assert.assertTrue(raiseComplaintPage.isSuccessToastDisplayed(),"Dispute Raised toast message NOT found");
    }

    @And("user clicks Okay button")
    public void user_clicks_okay_button() {
        raiseComplaintPage.clickDisputeOkayButton();
    }

    @Then("user verifies complaint status is raised")
    public void user_verifies_complaint_status_raised() {
        Assert.assertTrue(raiseComplaintPage.isComplaintStatusRaised(),"Complaint status NOT in RAISED state");
    }

     // ==================================================VIEW ALL TICKETS===================================================

    @When("user clicks on View All Tickets")
    public void user_clicks_view_all_tickets() {
        raiseComplaintPage.clickViewAllTickets();
    }

    @When("user clicks on Back button")
    public void user_clicks_back_button() {
        raiseComplaintPage.clickBackButton();
    }

    @Then("user verifies user navigates back to Passbook screen")
    public void user_verifies_back_to_passbook() {
        Assert.assertTrue(raiseComplaintPage.isElementPresent(raiseComplaintPage.PASSBOOK_IMAGE),
                "User did NOT navigate back to Passbook page");
    }


}

//    @When("user clicks on the Passbook icon")
//    public void user_clicks_on_passbook_icon() throws InterruptedException {
//        Thread.sleep(2000);
//        raiseComplaintPage.clickPassbookImage();
//    }
//
//    @And("user selects the first transaction")
//    public void user_selects_the_first_transaction() throws InterruptedException {
//        Thread.sleep(2000);
//        raiseComplaintPage.clickFirstTransaction();
//    }
//
//    @Then("transaction should be successful")
//    public void transaction_should_be_successful() throws InterruptedException {
//        Thread.sleep(2000);
//        raiseComplaintPage.isPaymentSuccessMessageDisplayed();
//    }
//
//    @And("user clicks on {string} icon")
//    public void user_clicks_on_icon(String icon) throws InterruptedException {
//        Thread.sleep(2000);
//        raiseComplaintPage.clickHavingIssuesIcon();
//    }
//
//    @And("the user clicks on View All Tickets")
//    public void theUserClicksOnViewAllTickets() throws InterruptedException {
//        Thread.sleep(3000);
//        raiseComplaintPage.clickViewAllTickets();
//    }
//
//    @Then("user back from view all tickets page")
//    public void user_back_from_view_all_tickets_page() throws InterruptedException {
//        Thread.sleep(2000);
//        raiseComplaintPage.clickBackButton();
//    }
//
//    @Then("user verifies the Need Help header is displayed")
//    public void userVerifiesTheNeedHelpHeaderIsDisplayed() {
//        raiseComplaintPage.isHeaderDisplayed();
//    }
//
//    @And("user selects complaint reason {string}")
//    public void user_selects_complaint_reason(String reason) {
//        raiseComplaintPage.selectReasonDidNotDo();
//    }
//
//    @And("user clicks on Raise Dispute button")
//    public void user_clicks_on_raise_dispute_button() {
//        raiseComplaintPage.clickRaiseDispute();
//    }
//
//    @And("user clicks on Okay button")
//    public void user_clicks_on_okay_button() {
//        raiseComplaintPage.clickDisputeOkayButton();
//    }
//
////    @Then("complaint should be raised successfully")
////    public void complaint_should_be_raised_successfully() {
////
////
////     }
//
//
//}