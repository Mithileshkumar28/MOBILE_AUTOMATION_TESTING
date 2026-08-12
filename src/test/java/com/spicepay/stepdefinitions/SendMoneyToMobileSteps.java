package com.spicepay.stepdefinitions;

import com.spicepay.pages.SendMoneyToMobile;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class SendMoneyToMobileSteps {

    private final SendMoneyToMobile sendMoneyToMobile;
    private final TestContext context;

    public SendMoneyToMobileSteps() {
        this.context = TestContext.getInstance();
        this.sendMoneyToMobile = context.sendMoneyToMobile;  // ← FIXED
    }

    @Given("user clicks on To Mobile button")
    public void user_clicks_on_to_mobile_button() throws InterruptedException {
        sendMoneyToMobile.clickToMobileButton();
        Thread.sleep(2000);
    }

    @When("user enters the mobile number {string}")
    public void user_enters_the_mobile_number(String number) throws InterruptedException {
        sendMoneyToMobile.enterMobileNumber(number);
        Thread.sleep(4000);
    }

    @When("user clicks on Pay button")
    public void user_clicks_on_pay_button() throws InterruptedException {
        sendMoneyToMobile.clickOnPayButton1();
        Thread.sleep(2000);
    }

    @When("user enters amount {string} in amount field")
    public void user_enters_amount_in_amount_field(String amount) throws InterruptedException {
        Thread.sleep(2000);
        sendMoneyToMobile.enterAmountInTextAmountField(amount);
    }

    @Then("user click on Pay button")
    public void userClickOnPayButton() throws InterruptedException {
        Thread.sleep(2000);
        sendMoneyToMobile.clickOnPayButton1();
    }


    @When("user enters PIN 2600")
    public void user_enters_pin_2600() throws InterruptedException {
        sendMoneyToMobile.enterPIN2600();
        Thread.sleep(2000);
    }

    @And("user clicks on Submit button on send money To Mobile")
    public void userClicksOnSubmitButtonOnSendMoneyToMobile() throws InterruptedException {
        Thread.sleep(2000);
        sendMoneyToMobile.clickOnSubmitButton();
    }

    @Then("money transferred successfully page should be displayed")
    public void moneyTransferredSuccessfullyPageShouldBeDisplayed() throws InterruptedException {
        Thread.sleep(2000);
        sendMoneyToMobile.verifyMoneyTransferredSuccessfullyPage();
    }

    @Then("user clicks on Back button from success screen")
    public void user_clicks_on_back_button_from_success_screen() throws InterruptedException {
        sendMoneyToMobile.clickOnBackBtnFromMoneyTransferredSuccessfullyScreen();
        Thread.sleep(2000);
    }

    @And("user clicks closes the feedback popup")
    public void userClicksClosesTheFeedbackPopup() throws InterruptedException {
        sendMoneyToMobile.ClickCloseFeedbackPopup();
        Thread.sleep(2000);
    }

}