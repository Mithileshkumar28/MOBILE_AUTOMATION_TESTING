package com.spicepay.stepdefinitions;

import com.spicepay.pages.AddMoneyPage;
import io.cucumber.java.en.*;

public class AddMoneySteps {

    private final AddMoneyPage addMoneyPage;
    private final TestContext context;

    public AddMoneySteps() {
        this.context = TestContext.getInstance();
        this.addMoneyPage = context.getAddMoneyPage();  // ← FIXED
    }

    @When("the user taps on Add or Withdraw Money")
    public void tapAddOrWithdraw() {
        addMoneyPage.clickAddOrWithdrawButton();
    }

    @And("the user enters amount {string}")
    public void enterAmount(String amount) {
        addMoneyPage.enterAmount();
    }

    @Then("the amount is verified")
    public void verifyAmount() {
        addMoneyPage.verifyAmount();
    }

    @When("the user taps on Proceed to add")
    public void tapProceedToAdd() {
        addMoneyPage.clickProceedToAddButton();
    }

    @Then("payment methods should be displayed")
    public void verifyPaymentMethods() {
        addMoneyPage.verifyChoosePaymentMethod();
    }

    @When("the user selects Net Banking")
    public void selectNetBanking() throws InterruptedException {
        Thread.sleep(5000);
        addMoneyPage.clickNetBankingButton();
    }

    @When("the user selects Net Banking Again")
    public void clickNetBankingButtonAgain() throws InterruptedException {
        Thread.sleep(4000);
        addMoneyPage.clickNetBankingButtonAgain();
    }

    @When("the user taps the Back button on the Total Payment page")
    public void the_user_taps_the_back_button_on_the_total_payment_page() throws InterruptedException {
        Thread.sleep(2000);
        addMoneyPage.tapBackFromTotalPaymentPage();
    }

    @And("the user taps the Cards Credit Debit button")
    public void the_user_taps_the_cards_credit_debit_button() throws InterruptedException {
        Thread.sleep(2000);
        addMoneyPage.tapCardsDebitCreditBtn();
    }

    @Then("the user enters the Card number {string}")
    public void theUserEntersTheCardNumber(String arg0) throws InterruptedException {
        Thread.sleep(3000);
        addMoneyPage.enterCardDetails();
    }

    @Then("the user clicks on the Back button on the Credit and Debit Card page")
    public void the_user_clicks_on_the_back_button_on_the_credit_and_debit_card_page() throws InterruptedException {
        Thread.sleep(2000);
        addMoneyPage.clickOnBackBtnCreditDebitPage();
    }

    @And("user clicks on sidebar back button")
    public void user_clicks_on_sidebar_back_button() {
        addMoneyPage.clickSidebarBackBtn();
    }

    @And("user clicks on Yes Cancel button")
    public void user_clicks_on_yes_cancel_button() throws InterruptedException {
        Thread.sleep(4000);
        addMoneyPage.clickYesCancelButton();
    }

    @And("user clicks on choose payment method cross button")
    public void userClicksOnChoosePaymentMethodCrossButton() throws InterruptedException {
        Thread.sleep(2000);
        addMoneyPage.clickChoosePaymentMethodCrossBtn();
    }

    @And("user clicks on Back button from amount screen")
    public void user_clicks_on_back_button_from_amount_screen() throws InterruptedException {
        Thread.sleep(2000);
        addMoneyPage.clickBackBtnFromAmountScreen();
    }


}

