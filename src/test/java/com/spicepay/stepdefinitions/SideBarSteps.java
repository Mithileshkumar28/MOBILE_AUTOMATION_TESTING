 package com.spicepay.stepdefinitions;

import com.spicepay.pages.SideBarPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SideBarSteps {

    private final TestContext context;
    private final SideBarPage sideBarPage;

    public SideBarSteps() {
        this.context = TestContext.getInstance();
        this.sideBarPage = context.getSideBarPage();
    }


    @When("user clicks on ImageView1")
    public void click_imageView1() throws InterruptedException {
        Thread.sleep(3000);
        sideBarPage.clickImageView1();
    }

    @Then("ImageView1 should be displayed")
    public void verify_imageView1() throws InterruptedException {
        Thread.sleep(3000);
        sideBarPage.isImageView1Displayed();
    }

    @And("user clicks on QR code button")
    public void userClicksOnQRCodeButton() {
        sideBarPage.clickOnQrCode();
    }

    @Then("QR code image should be displayed")
    public void qrCodeImageShouldBeDisplayed() throws InterruptedException {
        sideBarPage.verifyQrCodeImage();
    }

    @And("user clicks on ImageView2")
    public void userClicksOnImageView() throws InterruptedException {
        Thread.sleep(2000);
        sideBarPage.clickOnImageView2();
    }

    @Given("user is on UPI Automatic Payments screen")
    public void userIsOnUPIAutomaticPaymentsScreen() throws InterruptedException {
        Thread.sleep(2000);
        sideBarPage.clickOnUPI_AutomaticPayments();
    }

    @Then("UPI Automatic Payments text should be displayed")
    public void upiAutomaticPaymentsTextShouldBeDisplayed() throws InterruptedException {
        Thread.sleep(2000);
        sideBarPage.verifyUPI_AutomaticPaymentsText();
    }

    @When("user clicks on My Mandates button")
    public void userClicksOnMyMandatesButton() throws InterruptedException {
        Thread.sleep(2000);
        sideBarPage.clickOnMyMandatesBtn();
    }

    @Then("user should see My Mandates screen")
    public void userShouldSeeMyMandatesScreen() throws InterruptedException {
        Thread.sleep(2000);
        sideBarPage.clickOnREQUEST_PAYMENTS_BUTTON();
    }

    @When("user clicks Request, Active and History tabs")
    public void userClicksRequestActiveAndHistoryTabs() throws InterruptedException {
        Thread.sleep(2000);
        sideBarPage.clickOnACTIVE_PAYMENTS_BUTTON();
    }

    @Then("user should be navigated back to previous screen")
    public void userShouldBeNavigatedBackToPreviousScreen() throws InterruptedException {
        sideBarPage.clickOnHISTORY_PAYMENTS_BUTTON();
    }

    @When("user clicks on Scan and Setup New button")
    public void userClicksOnScanAndSetupNewButton() throws InterruptedException {
        Thread.sleep(2000);
        sideBarPage.clickOnScanAndSetupNewBtn();
    }

    @Then("Scan Any QR Code screen should be displayed")
    public void scanAnyQRCodeScreenShouldBeDisplayed() throws InterruptedException {
        Thread.sleep(2000);
        sideBarPage.verify_SCAN_ANY_QR_CODE();
    }

    @Then("user clicks on flash light")
    public void userClicksOnFlashLight() throws InterruptedException {
        Thread.sleep(2000);
        sideBarPage.clickOnQR_FLASH_LIGHT();
    }

    @When("user clicks on ImageView3 icon")
    public void user_clicks_on_imageview3_icon() throws InterruptedException {
        Thread.sleep(2000);
        sideBarPage.clickOnImageView3();
    }

    @Then("FREQUENTLY ASKED QUESTIONS button should be displayed")
    public void frequentlyASKEDQUESTIONSButtonShouldBeDisplayed() throws InterruptedException {
        Thread.sleep(2000);
        sideBarPage.verifyFREQUENTLY_ASKED_QUESTIONS_BUTTON();
    }

    @When("user clicks on Privacy Policy button")
    public void userClicksOnPrivacyPolicyButton() throws InterruptedException {
        Thread.sleep(2000);
        sideBarPage.clickOnPRIVACY_POLICY_BUTTON();
    }

    @When("user clicks on image icon4")
    public void user_clicks_on_image_icon4() throws InterruptedException {
        Thread.sleep(2000);
        sideBarPage.clickOnImageView4();
     }

    @When("user taps on Settings button")
    public void user_taps_on_settings_button() throws InterruptedException {
        Thread.sleep(2000);
        sideBarPage.clickOnSettingsBtn();
    }

    @When("user taps on Forgot PIN option")
    public void user_taps_on_forgot_pin_option() throws InterruptedException {
        Thread.sleep(2000);
        sideBarPage.clickOnForgotPin();
    }

    @Then("verify text {string} is displayed")
    public void verify_text_is_displayed(String expectedText) throws InterruptedException {
        Thread.sleep(2000);
        sideBarPage.VerifyTextEnterLast4digitOfAadhaarNumber();
     }

    @When("user enters last 4 digits in input text field")
    public void user_enters_last_4_digits_in_input_text_field() throws InterruptedException {
        Thread.sleep(2000);
        sideBarPage.enterLast$DigitsInputTextField();
     }

    @When("user taps on Lock Your Account button")
    public void user_taps_on_lock_your_account_button() throws InterruptedException {
        Thread.sleep(2000);
        sideBarPage.clickOnLockYourAccount();
     }


    @When("user taps on {string} radio button")
    public void userTapsOnRadioButton(String arg0) throws InterruptedException {
        Thread.sleep(2000);
        sideBarPage.clickOnLockAccountUntilYourNextUnlockRadioBtn();
    }
//
@When("user taps on Close Account button")
public void user_taps_on_close_account_button() throws InterruptedException {
    Thread.sleep(2000);
    sideBarPage.clickOnCloseAccountBtn();
}

    @When("user selects reason {string}")
    public void user_selects_reason(String reason) throws InterruptedException {
        Thread.sleep(2000);
        sideBarPage.selectUNHAPPY_WITH_SERVICE_PROVIDED();
    }

    @Then("verify Close Account button is displayed")
    public void verify_close_account_button_is_displayed() throws InterruptedException {
      sideBarPage.verifyCloseAccountButton();
    }

    @When("user taps on Blocked Contacts button")
    public void user_taps_on_blocked_contacts_button() throws InterruptedException {
        Thread.sleep(2000);
        sideBarPage.clickOnBlockedContactsBtn();
    }

    @When("user taps on Disable UPI Account option")
    public void user_taps_on_disable_upi_account_option() throws InterruptedException {
        Thread.sleep(2000);
        sideBarPage.clickOnDisableUPIAccount();
    }

//    @Then("verify {string} text is displayed")
//    public void verify_text_is_displayed() {
//        sideBarPage.verifyDO_YOU_WANT_TO_DISABLE_UPI_ACCOUNT_TEXT();
//    }

    @When("user taps on No button")
    public void user_taps_on_no_button() throws InterruptedException {
        Thread.sleep(2000);
        sideBarPage.clickOnNoButton();
    }

    @When("user taps on DOES AND DOES NOT option")
    public void user_taps_on_does_and_does_not_option() throws InterruptedException {
        Thread.sleep(2000);
        sideBarPage.clickOnDOES_AND_DO_NOT();
    }

    @When("user taps on Wallet Settings option")
    public void user_taps_on_wallet_settings_option() throws InterruptedException {
        Thread.sleep(2000);
        sideBarPage.clickOnWalletSettings();
    }

    @When("user taps on My Nominee UPI ID option")
    public void user_taps_on_my_nominee_upi_id_option() throws InterruptedException {
        Thread.sleep(2000);
        sideBarPage.clickOnMyNomineeUpiId();
    }

    @When("user taps on close cross button")
    public void user_taps_on_close_cross_button() throws InterruptedException {
         sideBarPage.clickOnCloseCrossButton();
    }

    @When("user taps on imageView5")
    public void user_taps_on_imageview5() throws InterruptedException {
        Thread.sleep(2000);
        sideBarPage.clickOnImageView5();
    }

    @When("user taps on Change language button")
    public void userTapsOnChangeLanguageButton() {
        sideBarPage.clickOnChangeLanguage();
    }

    @When("user selects Hindi language")
    public void userSelectsHindiLanguage() {
        sideBarPage.selectHindiLanguage();
    }

    @When("user clicks on लागू करें button")
    public void userClicksOnलागूकरेंButton() {
        sideBarPage.clickApplyButton();
    }
    @When("user click on image view {int}")
    public void user_click_on_image_view(Integer index) {
        sideBarPage.clickOnImageView7();
    }

    @When("user click on change language 2")
    public void user_click_on_change_language_2() {
        sideBarPage.clickOnChangeLanguage2();
    }
    @When("user select english language")
    public void user_select_english_language() {
        sideBarPage.selectEnglishLanguage();
     }


}