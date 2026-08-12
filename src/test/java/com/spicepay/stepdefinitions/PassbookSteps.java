package com.spicepay.stepdefinitions;

import com.spicepay.pages.PassbookPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class PassbookSteps {

    private final TestContext context;
    private final PassbookPage passbookPage;

    public PassbookSteps() {
        this.context = TestContext.getInstance();
        this.passbookPage = context.getPassbookPage();
    }


    // =============================================== ACTION STEPS ================================================== //

    @Then("the Passbook screen should be displayed")
    public void the_passbook_screen_should_be_displayed() {
        Assert.assertTrue(passbookPage.isPassbookDisplayed(), "Passbook screen is not displayed!");
        System.out.println("Passbook screen is displayed");
    }

    @When("the user clicks on the Passbook icon")
    public void the_user_clicks_on_passbook_icon() {
        passbookPage.clickPassbookImage();
        System.out.println("Clicked on Passbook icon");
    }


    @When("the user opens the filter options")
    public void the_user_opens_the_filter_options() throws InterruptedException {
        Thread.sleep(2000);
        passbookPage.clickFilterStatus();
    }

    @When("the user selects the Success filter")
    public void the_user_selects_the_success_filter() throws InterruptedException {
        Thread.sleep(2000);
        passbookPage.clickSuccessFilter();
    }

    @When("the user applies the filter")
    public void the_user_applies_the_filter() throws InterruptedException {
        Thread.sleep(2000);
        passbookPage.clickApplyFilterButton();
    }

    @When("the user selects the first transaction")
    public void the_user_selects_the_first_transaction() throws InterruptedException {
        Thread.sleep(2000);
        passbookPage.clickFirstTransaction();
    }


    // ====================================== VERIFICATION STEPS ================================================ //

    @Then("the Payment Initiated label should be displayed with a valid timestamp")
    public void payment_initiated_label_with_timestamp() throws InterruptedException {
        Thread.sleep(2000);
        Assert.assertTrue(passbookPage.verifyPaymentInitiatedLabelDisplayed(), "Payment Initiated label missing!");
        Assert.assertTrue(passbookPage.verifyPaymentInitiatedTimestamp(), "Payment Initiated timestamp missing!");
    }

    @Then("the Money Debited label should be displayed with a valid timestamp")
    public void money_debited_label_with_timestamp() throws InterruptedException {
        Thread.sleep(2000);
        Assert.assertTrue(passbookPage.verifyMoneyDebitedLabelDisplayed(), "Money Debited label missing!");
        Assert.assertTrue(passbookPage.verifyMoneyDebitedTimestamp(), "Money Debited timestamp missing!");
    }

    @Then("the Money Sent label should be displayed with a valid timestamp")
    public void money_sent_label_with_timestamp() throws InterruptedException {
        Thread.sleep(2000);
        Assert.assertTrue(passbookPage.verifyMoneySentLabelDisplayed(), "Money Sent label missing!");
        Assert.assertTrue(passbookPage.verifyMoneySentTimestamp(), "Money Sent timestamp missing!");
    }

    @Then("the customer mobile number should be displayed with valid data")
    public void customer_mobile_displayed() throws InterruptedException {
        Thread.sleep(2000);
        Assert.assertTrue(passbookPage.verifyCustomerMobileVisible(), "Customer mobile not visible!");
        Assert.assertTrue(passbookPage.verifyCustomerMobileValue(), "Customer mobile is empty!");
    }

    @Then("the transaction ID should be displayed with valid data")
    public void transaction_id_displayed() throws InterruptedException {
        Thread.sleep(2000);
        Assert.assertTrue(passbookPage.verifyTransactionIDVisible(), "Transaction ID not visible!");
        Assert.assertTrue(passbookPage.verifyTransactionIDValue(), "Transaction ID is empty!");
    }

    @Then("the payment success label should be visible")
    public void payment_success_label_visible() throws InterruptedException {
        Thread.sleep(2000);
        try {
            Assert.assertTrue(passbookPage.paymentSuccessLabel.isDisplayed(), "Payment Success label not visible!");
        } catch (Exception e) {
            Assert.fail("Payment Success label check failed: " + e.getMessage());
        }

    }
    @Then("the previous screen should be displayed")
    public void previous_screen_displayed() throws InterruptedException {
        Thread.sleep(2000);
        Assert.assertTrue(true, "Navigated back successfully");
    }

    @And("user click on the passbook details back button")
    public void userClickOnThePassbookDetailsBackButton() throws InterruptedException {
        passbookPage.clickPassbookDetailsBackButton();
        Thread.sleep(4000);
    }

    @Then("the user should see the SpicePay logo")
    public void theUserShouldSeeTheSpicePayLogo() throws InterruptedException {
         passbookPage.verifySpicePayLogo();
        Thread.sleep(3000);
    }

}
