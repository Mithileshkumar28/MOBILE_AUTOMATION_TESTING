package com.spicepay.stepdefinitions;

import com.spicepay.pages.DashboardPage;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static com.spicepay.driver.MobileUtils.getDriver;

public class DashboardSteps {

private final TestContext context;
private final DashboardPage dashboardPage;

    public DashboardSteps(){
        this.context = TestContext.getInstance();
        this.dashboardPage = context.getDashboardPage();
    }

    // ---------------- Action Steps ----------------
    @When("the user clicks Add or Withdraw Money button")
    public void click_add_or_withdraw_button() throws InterruptedException {
        Thread.sleep(1000);
        dashboardPage.clickAddOrWithdrawButton();
    }
    @And("user clicks on back button from add money page")
    public void user_clicks_on_back_button_from_add_money_page() throws InterruptedException {
        Thread.sleep(1000);
        dashboardPage.clickBackBtnFromAddMoneyPage();
    }

    @When("the user clicks Send Money button")
    public void click_send_money_button() throws InterruptedException {
        Thread.sleep(1000);
        dashboardPage.clickSendMoneyButton();
    }

    @When("the user clicks Profile Icon")
    public void click_profile_icon() throws InterruptedException {
        Thread.sleep(1000);
        dashboardPage.clickProfileIcon();
    }

    // ---------------- Verification Steps ----------------
    @Then("Add or Withdraw Money button should be displayed")
    public void verify_add_or_withdraw_button_displayed() throws InterruptedException {
        Thread.sleep(1000);
        dashboardPage.verifyAddOrWithdrawButtonDisplayed();
    }

    @Then("Send Money button should be displayed")
    public void verify_send_money_button_displayed() throws InterruptedException {
        Thread.sleep(1000);
        dashboardPage.verifySendMoneyButtonDisplayed();
    }

    @Then("Profile Icon should be displayed")
    public void verify_profile_icon_displayed() throws InterruptedException {
        Thread.sleep(1000);
        dashboardPage.verifyProfileIconDisplayed();
    }
}
