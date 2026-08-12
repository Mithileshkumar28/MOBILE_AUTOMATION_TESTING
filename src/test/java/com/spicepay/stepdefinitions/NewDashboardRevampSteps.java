package com.spicepay.stepdefinitions;

import com.spicepay.pages.NewDashboardRevamp;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import static com.spicepay.driver.MobileUtils.driver;
import static com.spicepay.driver.MobileUtils.getDriver;

public class NewDashboardRevampSteps {

    private final TestContext context;
    private final NewDashboardRevamp newDashboardRevamp;

    public NewDashboardRevampSteps() {
        this.context = TestContext.getInstance();
        this.newDashboardRevamp = context.getNewDashboardRevamp();
    }


    // ===================================== Add Money / Account ================================================

    @Given("the user is on the Wallet page")
    public void user_is_on_wallet_page() {
        // Assumes app is already launched and on Wallet page
    }

    @When("the user clicks on hide show balance")
    public void click_hide_show_balance() {
        newDashboardRevamp.clickHideShowBalance();
    }

    @When("the user clicks on Add or Withdraw Money")
    public void click_add_or_withdraw_money() {
        newDashboardRevamp.clickAddOrWithdrawButton();
    }

    @Then("the user navigates back from Add Money")
    public void back_from_add_money() throws InterruptedException {
        newDashboardRevamp.clickBackFromAddMoney();
    }

    @When("the user scrolls up the page")
    public void user_scrolls_up_the_page() throws InterruptedException {
        Thread.sleep(2000);
        newDashboardRevamp.swipeUp10PercentPage();
    }

    @When("the user clicks on View All")
    public void click_view_all() {
        newDashboardRevamp.clickViewAll();
    }

    @Then("the user navigates back from View All")
    public void back_from_view_all() throws InterruptedException {
        newDashboardRevamp.clickBackFromViewAll();
    }

    @When("the user clicks on To Mobile button")
    public void click_to_mobile_button() {
        newDashboardRevamp.clickToMobileButton();
    }

    @Then("the user navigates back from Send Money section")
    public void back_from_send_money() {
        newDashboardRevamp.clickBackFromSendMoney();
    }

    @When("the user clicks on Language Change button")
    public void click_language_change_button() {
        newDashboardRevamp.clickLanguageChangeButton();
    }

    @When("the user selects Hindi UPI ID")
    public void select_hindi_upi_id() {
        newDashboardRevamp.clickHindiUpiId();
    }

    @Then("the user navigates back from Change Language")
    public void back_from_change_language() {
        newDashboardRevamp.clickBackFromChangeLanguage();
    }

    @Then("the user clicks on Profile icon")
    public void theUserClicksOnProfileIcon() throws InterruptedException {
        Thread.sleep(2000);
        newDashboardRevamp.clickProfileIcon();
    }

    @And("user clicks on change language button")
    public void user_clicks_on_change_language_button() {
        newDashboardRevamp.clickChangeLanguageButton();
    }

    @And("user clicks on English Hello option")
    public void user_clicks_on_english_hello_option() throws InterruptedException {
        newDashboardRevamp.clickEnglishHelloOption();
    }

    @And("user clicks on Apply button")
    public void user_clicks_on_apply_button() throws InterruptedException {
        newDashboardRevamp.clickApplyButton();
        Thread.sleep(2000);
    }

    @And("user clicks on profile icon 2")
    public void user_clicks_on_profile_icon_2() throws InterruptedException {
        Thread.sleep(2000);
        newDashboardRevamp.clickProfileIco2();
    }

    @And("user clicks on Need Help button")
    public void user_clicks_on_need_help_button() throws InterruptedException {
        Thread.sleep(2000);
        newDashboardRevamp.clickNeedHelpButton();
    }

}