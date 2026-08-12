package com.spicepay.stepdefinitions;

import com.spicepay.pages.SendMoneyToBankPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.testng.Assert.assertTrue;

public class SendMoneyToBankSteps {

    private final TestContext context;
    private final SendMoneyToBankPage sendMoneyPage;

    public SendMoneyToBankSteps() {
        this.context = TestContext.getInstance();
        this.sendMoneyPage = context.getSebSendMoneyPage();
    }

    // =====================================================================
    //                   SEND MONEY → TO BANK ACCOUNT
    // =====================================================================

    @Given("user selects To Bank Account option")
    public void user_selects_to_bank_account_option() throws InterruptedException {
        Thread.sleep(3000);
        sendMoneyPage.clickToBankAccount();
    }

    @When("user enters bank account number")
    public void user_enters_bank_account_number() throws InterruptedException {
        Thread.sleep(3000);
        sendMoneyPage.enterAccountNumber();
    }

    @When("user re-enters bank account number")
    public void user_re_enters_bank_account_number() throws InterruptedException {
        Thread.sleep(3000);
        sendMoneyPage.enterReAccountNumber();
    }

    @When("user enters IFSC code")
    public void user_enters_ifsc_code() throws InterruptedException {
        Thread.sleep(3000);
        sendMoneyPage.enterIFSCCode();
    }

    @When("user enters recipient name")
    public void user_enters_recipient_name() throws InterruptedException {
        Thread.sleep(3000);
        sendMoneyPage.enterRecipientName();
    }

    @When("user hides the keyboard")
    public void user_hides_the_keyboard() throws InterruptedException {
        Thread.sleep(3000);
        sendMoneyPage.hideKeyboard();
    }

    @When("user clicks on Send Money button")
    public void user_clicks_on_send_money_button() throws InterruptedException {
        Thread.sleep(3000);
        sendMoneyPage.clickSendMoneyButton();
    }

    @When("user enters transfer amount")
    public void user_enters_transfer_amount() throws InterruptedException {
        Thread.sleep(2000);
        sendMoneyPage.enterTransferAmount();
    }

    @And("user clicks Pay button")
    public void userClicksPayButton() throws InterruptedException {
        Thread.sleep(3000);
        sendMoneyPage.clickOnPayButton();
    }

    @When("user clicks on Password field")
    public void userClicksOnPasswordField() throws InterruptedException {
        Thread.sleep(3000);
        sendMoneyPage.clickOnPassword();
    }

    @When("user clicks on Submit button")
    public void userClicksOnSubmitButton() throws InterruptedException {
        Thread.sleep(3000);
        sendMoneyPage.clickOnSubmitButton();   // update with your page reference
    }

    @Then("success message should be displayed")
    public void successMessageShouldBeDisplayed() throws InterruptedException {
        Thread.sleep(3000);
        sendMoneyPage.verifyMoneyTransferredSuccessfully();

    }

    @And("user clicks back button from Money Transferred Successfully page")
    public void user_clicks_back_button_from_Money_Transferred_Successfully_page() throws InterruptedException {
        Thread.sleep(3000);
        sendMoneyPage.clickOnBackBtnFromMoneyTransferredSuccessfullyPage();
    }

    @And("user closes the feedback popup")
    public void userClosesTheFeedbackPopup() throws InterruptedException {
        Thread.sleep(3000);
        sendMoneyPage.closeFeedbackPopup();

    }
}