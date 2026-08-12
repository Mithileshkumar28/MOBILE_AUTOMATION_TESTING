package com.spicepay.stepdefinitions;

import com.spicepay.pages.BottomBarPage;
 import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class BottomBarSteps {

    private final TestContext context;
    private final BottomBarPage bottomBarPage;

    public BottomBarSteps() {
        this.context = TestContext.getInstance();
        this.bottomBarPage = context.getBottomBarPage();
    }


    @When("the user taps on My Card button")
    public void tapMyCard() {
        bottomBarPage.clickMyCardBtn();
    }

    @And("the user clicks on Show My QR")
    public void the_user_clicks_on_show_my_qr() throws InterruptedException {
        Thread.sleep(2000);
        bottomBarPage.clickOnShowMyQrBtn();
    }

    @And("the user verifies the QR image is visible")
    public void the_user_verifies_the_qr_image_is_visible() throws InterruptedException {
        Thread.sleep(2000);
        bottomBarPage.verifyQrCodeImage();
    }

    @When("the user clicks on the Back button on the QR Image page")
    public void click_back_btn_qr_image_page() throws InterruptedException {
        Thread.sleep(2000);
        bottomBarPage.clickOnBackBtnQrImagePage();
    }

    @When("the user clicks on the Mobile Number text field")
    public void click_mobile_no_text_field() throws InterruptedException {
        Thread.sleep(2000);
        bottomBarPage.clickOnMobileNoTextField();
    }

    @When("the user enters mobile number {string}")
    public void enter_mobile_number(String mobileNumber) throws InterruptedException {
        Thread.sleep(2000);
        bottomBarPage.enterMobileNumber();
    }


    @When("the user clicks on Pay button")
    public void the_user_clicks_on_pay_button() throws InterruptedException {
        Thread.sleep(2000);
        bottomBarPage.clickPayBtn();
    }

    @When("the user enters the PIN {int}")
    public void the_user_enters_the_pin(Integer int1) throws InterruptedException {
        Thread.sleep(2000);
        bottomBarPage.enterThePassword();
    }

    @When("the user clicks on the Pay button to proceed with the transaction")
    public void the_user_clicks_on_the_pay_button_to_proceed_with_the_transaction() throws InterruptedException {
        Thread.sleep(2000);
        bottomBarPage.clickOnPayButton();
    }

    @Then("the user clicks on the Submit button")
    public void the_user_clicks_on_the_submit_button() throws InterruptedException {
        Thread.sleep(2000);
        bottomBarPage.clickOnSubmitButton();
    }

    @Then("the user should see the Money Transferred Successfully message")
    public void the_user_should_see_the_money_transferred_successfully_message() throws InterruptedException {
        Thread.sleep(2000);
        bottomBarPage.verifyMoneyTransferredSuccessfullyMessage();
    }

    @Then("the user clicks on Back button from Money Transferred Successfully page")
    public void the_user_clicks_on_back_button_from_money_transferred_successfully_page() throws InterruptedException {
        Thread.sleep(2000);
        bottomBarPage.clickBackFromSuccessMessage();
    }
 }