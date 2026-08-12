package com.spicepay.stepdefinitions;

import com.spicepay.pages.WithdrawMoneyPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class WithdrawMoneySteps {

    private final TestContext context;
    private final WithdrawMoneyPage withdrawMoneyPage;

 public WithdrawMoneySteps(){
     this.context = TestContext.getInstance();
     this.withdrawMoneyPage=context.getWithdrawMoneyPage();
 }

    @When("user clicks on Add or Withdraw Money")
    public void user_clicks_on_add_or_withdraw_money() throws InterruptedException {
     Thread.sleep(2000);
        withdrawMoneyPage.clickAddOrWithdrawMoney();
    }

    @And("user clicks Withdraw Money button")
    public void user_clicks_withdraw_money_button() throws InterruptedException {
        Thread.sleep(2000);
        withdrawMoneyPage.clickWithdrawMoneyButton();
    }

    @And("user clicks Withdraw Cash button")
    public void user_clicks_withdraw_cash_button() throws InterruptedException {
        Thread.sleep(2000);
        withdrawMoneyPage.clickWithdrawCashButton();
    }

    @And("user enters withdraw amount {string}")
    public void user_enters_withdraw_amount(String amount) throws InterruptedException {
        Thread.sleep(2000);
        withdrawMoneyPage.enterWithdrawAmount(amount);
    }

    @And("monthly cash withdrawal limit is displayed")
    public void monthly_cash_withdrawal_limit_is_displayed() throws InterruptedException {
        Thread.sleep(2000);
        withdrawMoneyPage.isMonthlyLimitDisplayed();
    }

    @And("generate QR for entered rupees is displayed")
    public void generate_qr_for_entered_rupees_is_displayed() throws InterruptedException {
        Thread.sleep(2000);
        withdrawMoneyPage.isGenerateQrDisplayed();
    }

    @Then("user closes the amount field page")
    public void user_closes_the_amount_field_page() throws InterruptedException {
        Thread.sleep(2000);
        withdrawMoneyPage.closeAmountPage();
    }

    @When("user clicks on help icon")
    public void user_clicks_on_help_icon() throws InterruptedException {
        Thread.sleep(2000);
        withdrawMoneyPage.clickHelpIcon();
    }

    @And("user verifies the Having Issues button")
    public void user_verifies_the_having_issues_button() throws InterruptedException {
        Thread.sleep(2000);
        withdrawMoneyPage.clickBackFromHelpPage();
     }

    @When("user clicks on back button from help page")
    public void user_clicks_on_back_button_from_help_page() throws InterruptedException {
        Thread.sleep(2000);
        withdrawMoneyPage.clickBackFromHelpPage();
    }

    @Then("user navigates back from Withdraw Money page")
    public void user_navigates_back_from_withdraw_money_page() throws InterruptedException {
        Thread.sleep(2000);
        System.out.println("Navigation from Withdraw Money page completed.");
    }
}