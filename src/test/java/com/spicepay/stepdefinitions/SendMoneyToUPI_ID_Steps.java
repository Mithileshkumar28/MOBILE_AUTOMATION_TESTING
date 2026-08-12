package com.spicepay.stepdefinitions;

import com.spicepay.pages.SendMoneyToUPI_ID;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SendMoneyToUPI_ID_Steps {

    private final SendMoneyToUPI_ID sendMoneyToUPIId;
    private final TestContext context;

    public SendMoneyToUPI_ID_Steps() {
        this.context = TestContext.getInstance();
        this.sendMoneyToUPIId = context.sendMoneyToUPIId;  // ← FIXED

    }

    @Given("user taps on To UPI ID button")
    public void user_taps_on_to_upi_id_button() throws InterruptedException {
        Thread.sleep(2000);
        sendMoneyToUPIId.clickToUPIID();
    }

    @And("user verifies Send money using UPI ID screen")
    public void user_verifies_send_money_using_upi_id_screen() throws InterruptedException {
        Thread.sleep(2000);
        assert sendMoneyToUPIId.verifySendMoneyUPIIDScreen();
    }

    @When("user enters UPI ID {string}")
    public void user_enters_upi_id(String upiId) throws InterruptedException {
        Thread.sleep(2000);
        sendMoneyToUPIId.enterUPIID(upiId);
    }

    @And("user taps on Confirm button")
    public void user_taps_on_confirm_button() throws InterruptedException {
        Thread.sleep(2000);
        sendMoneyToUPIId.clickConfirmBtn();
    }

    @And("user taps on Pay button")
    public void user_taps_on_pay_button() throws InterruptedException {
        Thread.sleep(2000);
        sendMoneyToUPIId.clickOnPayButton();
    }

    @And("user enters amount {string}")
    public void user_enters_amount(String amount) throws InterruptedException {
        Thread.sleep(2000);
        sendMoneyToUPIId.enterAmount(amount);
    }

    @And("user enters UPI PIN")
    public void user_enters_upi_pin() throws InterruptedException {
        Thread.sleep(2000);
        sendMoneyToUPIId.enterUpiPin();
    }

    @And("user clicks on submit button")
    public void userClicksOnSubmitButton() {
        sendMoneyToUPIId.clickSubmitButton();
    }

    @Then("money should be transferred successfully")
    public void money_should_be_transferred_successfully() throws InterruptedException {
        Thread.sleep(2000);
        assert sendMoneyToUPIId.verifyMoneyTransferredSuccess();
    }

    @And("user navigates back from success page")
    public void user_navigates_back_from_success_page() throws InterruptedException {
        Thread.sleep(2000);
        sendMoneyToUPIId.clickBackBtnFromSuccessPage();
    }


}