package com.spicepay.stepdefinitions;


import com.spicepay.pages.IMPS_Page;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class IMPS_Steps {

    private final IMPS_Page impsPage;
    private final TestContext context;

    public IMPS_Steps() {
        this.context = TestContext.getInstance();
        this.impsPage = context.getImpsPage();
    }

    // ======================================================IMPS Steps===================================================

    @When("user clicks on IMPS To Beneficiary button")
    public void clickImpsToBeneficiary() throws InterruptedException {
        Thread.sleep(2000);
        impsPage.clickImpsToBeneficiaryButton();
    }

    @When("user selects already added beneficiary")
    public void user_selects_already_added_beneficiary() {
        impsPage.clickAlreadyAddedImpsBeneficiary();
    }

    @And("user enters amount")
    public void userEntersAmount() throws InterruptedException {
        Thread.sleep(2000);
        impsPage.enterImpsAmount();
    }

    @And("user clicks on IMPS Info icon")
    public void userClicksOnIMPSInfoIcon() throws InterruptedException {
        Thread.sleep(1000);
        impsPage.clickImpsInfoIconMessage();
    }

    @Then("user verifies IMPS info message")
    public void userVerifiesIMPSInfoMessage() throws InterruptedException {
        Thread.sleep(2000);
        impsPage.getImpsInfoMessage();
    }

    @And("user clicks on IMPS edit button")
    public void user_clicks_on_IMPS_edit_button() throws InterruptedException {
        Thread.sleep(2000);
        impsPage.clickImpsEditButton();
    }

    @Then("user clicks on IMPS radio button")
    public void user_clicks_on_imps_radio_button() throws InterruptedException {
        Thread.sleep(2000);
        impsPage.clickImpsRadioButton();
    }

    @And("user clicks on IMPS Pay button")
    public void userClicksOnIMPSPayButton() throws InterruptedException {
        impsPage.clickImpsPayButton1();
        Thread.sleep(6000);
    }

    @Then("user verifies confirm your transaction details")
    public void userVerifiesConfirmYourTransactionDetails() throws InterruptedException {
        Thread.sleep(1000);
        impsPage.verifyImpsConfirmTransactionDetails();
    }

    @And("user clicks on IMPS Submit button")
    public void userClicksOnIMPSSubmitButton() {
        impsPage.clickImpsSubmitButton();
    }
    @And("user clicks on cancel button")
    public void user_clicks_on_cancel_button() throws InterruptedException {
        Thread.sleep(1000);
        impsPage.clickCancelButton();
    }
    @And("user clicks on back button from Pay Beneficiary page")
    public void user_clicks_on_back_from_pay_beneficiary() throws InterruptedException {
        Thread.sleep(1000);
        impsPage.clickBackFromPayBeneficiaryPage();
    }

 /// /

    @When("user clicks on add new button")
    public void user_clicks_on_add_new_button() throws InterruptedException {
        Thread.sleep(1000);
        impsPage.clickAddNewButton();
    }

    @Then("user selects mobile number radio button")
    public void user_selects_mobile_number_radio_button() throws InterruptedException {
        Thread.sleep(1000);
        impsPage.clickMobileNumberRadioButton();
    }

    @And("user clicks on proceed button")
    public void user_clicks_on_proceed_button() throws InterruptedException {
        Thread.sleep(1000);
        impsPage.clickProceedButton();
    }

    @And("user enters mobile number {string}")
    public void user_enters_mobile_number(String mobile) throws InterruptedException {
        Thread.sleep(1000);
        impsPage.enterMobileNumber(mobile);
    }

    @And("user enters receiver name {string}")
    public void user_enters_receiver_name(String name) throws InterruptedException {
        Thread.sleep(1000);
        impsPage.enterReceiverName(name);
    }

    @Then("user verifies Max: ₹2 Lacs")
    public void user_verifies_max_2_lacs() throws InterruptedException {
        Thread.sleep(1000);
        impsPage.verifyMax2LakhsText();
    }

    @And("user clicks on Add Beneficiary")
    public void user_clicks_on_add_beneficiary() throws InterruptedException {
        Thread.sleep(1000);
        impsPage.clickAddBeneficiaryButton();
    }

    @And("user clicks on back button")
    public void user_clicks_on_back_button() throws InterruptedException {
        Thread.sleep(1000);
        impsPage.clickBackButton();
    }

    @When("user clicks on add new button{int}")
    public void userClicksOnAddNewButton(int arg0) throws InterruptedException {
        Thread.sleep(1000);
        impsPage.clickAddNewButton2();
    }

    @Then("user selects UPI ID radio button")
    public void user_selects_upi_id_radio_button() throws InterruptedException {
        Thread.sleep(1000);
        impsPage.clickUpiIdRadioButton();
    }

    @And("user clicks on proceed button{int}")
    public void userClicksOnProceedButton(int arg0) {
        impsPage.clickProceedButton2();
    }
    @Then("user verifies Add Beneficiary through text")
    public void user_verifies_add_beneficiary_through_text() throws InterruptedException {
        Thread.sleep(1000);
        impsPage.verifyAddBeneficiaryThrough();
    }

    @And("user enters the UPI ID {string}")
    public void user_enters_the_upi_id(String upiId) throws InterruptedException {
        Thread.sleep(1000);
        impsPage.enterUpiId(upiId);
    }
    @Then("user verifies Max amount ₹2 Lacs")
    public void user_verifies_max_amount() throws InterruptedException {
        Thread.sleep(1000);
        impsPage.verifyMaxAmount200K();
    }

    @And("user clicks on back button from My Beneficiary page")
    public void user_clicks_on_back_from_my_beneficiary_page() throws InterruptedException {
        Thread.sleep(1000);
        impsPage.clickBackFromMyBeneficiaryPage();
    }

    @And("user clicks on back button from Add Beneficiary through Bank Account page")
    public void user_clicks_on_back_from_add_beneficiary() throws InterruptedException {
        Thread.sleep(1000);
        impsPage.clickBackFromAddBeneficiaryThroughBankAccountPage();
    }
    @Then("user should see the SpicePay logo on the IMPS page")
    public void user_should_see_spice_pay_logo() throws InterruptedException {
        Thread.sleep(1000);
        impsPage.verifySpicePayLogo();
    }

}