package com.spicepay.pages;

import com.spicepay.driver.MobileUtils;
import org.checkerframework.checker.units.qual.A;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

import java.time.Duration;

public class SideBarPage {

    private AppiumDriver driver;
    private MobileUtils utils;

    public SideBarPage(AppiumDriver driver, MobileUtils utils) {
        this.driver = driver;
        this.utils = utils;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    //========================================= PageFactory WebElements===================================================


    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView[1]")
    private WebElement imageView1;

    @FindBy(xpath = "//android.view.View[contains(@content-desc,'My QR Code') and contains(@content-desc,'Generate QR Code')]\n")
    private WebElement QR_CodeBtn;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.ImageView[2]")
    private WebElement QrCodeImage;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView[1]")
    private WebElement imageView2;

    @FindBy(xpath = "//android.widget.ImageView[contains(@content-desc,'UPI Automatic Payments')]")
    private WebElement UPI_AutomaticPayments;

    @FindBy(xpath = "//android.view.View[@content-desc='UPI Automatic Payments ']")
    private WebElement verifyUPI_AutomaticPaymentsText;

    @FindBy(xpath = "//android.widget.ImageView[contains(@content-desc,'My Mandates')]")
    private WebElement MyMandatesBtn;

    @FindBy(xpath = "//android.view.View[contains(@content-desc,'Request Payments') and contains(@content-desc,'Tab 1')]")
    private WebElement REQUEST_PAYMENTS_BUTTON;

    @FindBy(xpath = "//android.view.View[contains(@content-desc,'Active Payments') and contains(@content-desc,'Tab 2')]")
    private WebElement ACTIVE_PAYMENTS_BUTTON;

    @FindBy(xpath = "//android.view.View[contains(@content-desc,'History Payments') and contains(@content-desc,'Tab 3')]")
    private WebElement HISTORY_PAYMENTS_BUTTON;

    @FindBy(xpath = "//android.widget.ImageView[contains(@content-desc,'Scan and Setup New')]")
    private WebElement ScanAndSetupNewBtn;

    @FindBy(xpath = "//android.view.View[@content-desc='Scan Any QR Code']")
    private WebElement VERIFY_SCAN_ANY_QR_CODE;

    @FindBy(xpath = "//android.widget.Button")
    private WebElement QR_FLASH_LIGHT;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView[1]")
    private WebElement imageView3;

    @FindBy(xpath = "//android.view.View[@content-desc='Frequently Asked Questions']")
    private WebElement verifyFREQUENTLY_ASKED_QUESTIONS_Btn;

    @FindBy(xpath = "//android.view.View[@content-desc='Privacy Policy']")
    private WebElement PRIVACY_POLICY_BUTTON;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView[1]")
    private WebElement imageView4;

    @FindBy(xpath = "//android.view.View[@content-desc='Settings']")
    private WebElement SettingsBtn;

    @FindBy(xpath = "//android.widget.ImageView[contains(@content-desc, 'Forgot Pin')]")
    private WebElement ForgotPin;

    @FindBy(xpath = "//android.view.View[@content-desc='Enter last 4 digits of Aadhaar Number']")
    private WebElement verifyTextEnterLast4digitOfAadhaarNumber;

    @FindBy(xpath = "//android.widget.EditText")
    private WebElement Last$DigitsInputTextField;

    @FindBy(xpath = "//android.widget.ImageView[contains(@content-desc,'Lock your account')]")
    private WebElement LockYourAccount;

    @FindBy(xpath = "//android.view.View[@content-desc='Lock Account until your next unlock']")
    private WebElement LockAccountUntilYourNextUnlockRadioBtn;

    @FindBy(xpath = "//android.widget.ImageView[contains(@content-desc,'Close Account') and contains(@content-desc,'Permanently close your account')]")
    private WebElement CloseAccountBtn;

    @FindBy(xpath = "//android.widget.ImageView[@content-desc='Unhappy with service provided']")
    private WebElement UNHAPPY_WITH_SERVICE_PROVIDED;

    @FindBy(xpath = "//android.widget.Button[@content-desc='Close Account']")
    private WebElement verifyCloseAccountButton;

    @FindBy(xpath = "//android.widget.ImageView[contains(@content-desc,'Blocked Contacts')]")
    private WebElement BlockedContactsBtn;

    @FindBy(xpath = "//android.widget.ImageView[contains(@content-desc, 'Disable UPI account')]")
    private WebElement DisableUPIAccount;

    @FindBy(xpath = "//android.view.View[@content-desc='Do you Want to Disable UPI Account?']")
    private WebElement DO_YOU_WANT_TO_DISABLE_UPI_ACCOUNT_TEXT;

    @FindBy(xpath = "//android.widget.Button[@content-desc='No']")
    private WebElement NoButton;

    @FindBy(xpath = "//android.widget.ImageView[@content-desc=\"Do's & Don't\n" +
            "Rules & Regulations to be kept in mind\"]")
    private WebElement DOES_AND_DO_NOT;

    @FindBy(xpath = "//android.widget.ImageView[contains(@content-desc,'Wallet Settings')]")
    private WebElement walletSettingsIcon;

    @FindBy(xpath = "//android.widget.ImageView[contains(@content-desc,'My Nominee UPI ID')]")
    private WebElement myNomineeUpiIdOption;

    @FindBy(xpath = "//android.widget.EditText")
    private WebElement upiIdInputField;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View[1]/android.view.View/android.widget.ImageView[1]")
    private WebElement closeCrossBtn;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView[1]")
    private WebElement imageView5;

    @FindBy(xpath = "//android.view.View[@content-desc='Change language']")
    private WebElement changeLanguageBtn;

    @FindBy(xpath = "//android.view.View[@content-desc='Hindi\nनमस्ते']")
    private WebElement hindiLanguageOption;

    @FindBy(xpath = "//android.widget.Button[@content-desc='लागू करें']")
    private WebElement applyButton;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView[1]")
    private WebElement imageView6;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView[1]")
    private WebElement imageView7;

    @FindBy(xpath = "//android.view.View[@content-desc='भाषा बदलें']")
    private WebElement changeLanguageBtn2;

    @FindBy(xpath = "//android.view.View[@content-desc='English\nHello']")
    private WebElement englishLanguageOption;

















    // ==================================================Action Methods=======================================================


    public void clickImageView1() {
        utils.click(imageView1);
        Assert.assertTrue(imageView1.isDisplayed(), "image View1 Is Displayed");
    }

    public void isImageView1Displayed() {
        Assert.assertTrue(imageView1.isDisplayed(), "image View1 Is Displayed");
    }

    public void clickOnQrCode() {
        utils.click(QR_CodeBtn);
    }

    public void verifyQrCodeImage() throws InterruptedException {
        Assert.assertTrue(QrCodeImage.isDisplayed(), "QR code image is not displayed");
        Thread.sleep(2000);
        driver.navigate().back();
    }

    public void clickOnImageView2() {
        utils.click(imageView2);
    }

    public void clickOnUPI_AutomaticPayments() {
        utils.click(UPI_AutomaticPayments);
    }

    public void verifyUPI_AutomaticPaymentsText() {
        Assert.assertTrue(verifyUPI_AutomaticPaymentsText.isDisplayed(), "UPI Automatic Payments Is Not Displayed");
    }

    public void clickOnMyMandatesBtn() {
        utils.click(MyMandatesBtn);
    }

    public void clickOnREQUEST_PAYMENTS_BUTTON() {
        utils.click(REQUEST_PAYMENTS_BUTTON);
    }

    public void clickOnACTIVE_PAYMENTS_BUTTON() {
        utils.click(ACTIVE_PAYMENTS_BUTTON);
    }

    public void clickOnHISTORY_PAYMENTS_BUTTON() throws InterruptedException {
        utils.click(HISTORY_PAYMENTS_BUTTON);
        Thread.sleep(2000);
        driver.navigate().back();
    }

    public void clickOnScanAndSetupNewBtn() {
        utils.click(ScanAndSetupNewBtn);
    }

    public void verify_SCAN_ANY_QR_CODE() throws InterruptedException {
        Assert.assertTrue(VERIFY_SCAN_ANY_QR_CODE.isDisplayed(), "Scan And QR Code Is Not Displayed");
    }

    public void clickOnQR_FLASH_LIGHT() throws InterruptedException {
        utils.click(QR_FLASH_LIGHT);
        Thread.sleep(2000);
        driver.navigate().back();
        Thread.sleep(2000);
        driver.navigate().back();
    }

    public void clickOnImageView3() {
        utils.click(imageView3);
    }

    public void verifyFREQUENTLY_ASKED_QUESTIONS_BUTTON() {
        Assert.assertTrue(verifyFREQUENTLY_ASKED_QUESTIONS_Btn.isDisplayed(), "Frequently Asked Questions Button Is Not Displayed");
    }

    public void clickOnPRIVACY_POLICY_BUTTON() throws InterruptedException {
        utils.click(PRIVACY_POLICY_BUTTON);
        Thread.sleep(2000);
        driver.navigate().back();
    }

    public void clickOnImageView4(){
        utils.click(imageView4);
    }
    public void clickOnSettingsBtn() {
        utils.click(SettingsBtn);
    }

    public void clickOnForgotPin() {
        utils.click(ForgotPin);
    }

    public void VerifyTextEnterLast4digitOfAadhaarNumber(){
        Assert.assertTrue(verifyTextEnterLast4digitOfAadhaarNumber.isDisplayed(),"Enter last 4 digits of Aadhaar Number Is Not Displayed");
    }

    public void enterLast$DigitsInputTextField() throws InterruptedException {
        utils.sendKeys(Last$DigitsInputTextField,"5743");
        Thread.sleep(2000);
        utils.hideKeyboard();
        Thread.sleep(2000);
        driver.navigate().back();
    }

    public void clickOnLockYourAccount(){
        utils.click(LockYourAccount);
    }
    public void clickOnLockAccountUntilYourNextUnlockRadioBtn() throws InterruptedException {
        utils.click(LockAccountUntilYourNextUnlockRadioBtn);
        Thread.sleep(2000);
        driver.navigate().back();
    }

    public void clickOnCloseAccountBtn(){
        utils.click(CloseAccountBtn);
    }

    public void selectUNHAPPY_WITH_SERVICE_PROVIDED(){
        utils.click(UNHAPPY_WITH_SERVICE_PROVIDED);
    }
    public void verifyCloseAccountButton() throws InterruptedException {
        Assert.assertTrue(verifyCloseAccountButton.isEnabled(),"Close Account Button is Not Clickable");
        Thread.sleep(2000);
        driver.navigate().back();
    }

    public void clickOnBlockedContactsBtn() throws InterruptedException {
        utils.click(BlockedContactsBtn);
        Thread.sleep(2000);
        driver.navigate().back();
    }

    public void clickOnDisableUPIAccount(){
        utils.click(DisableUPIAccount);
    }

//    public void verifyDO_YOU_WANT_TO_DISABLE_UPI_ACCOUNT_TEXT(){
//        Assert.assertTrue(DO_YOU_WANT_TO_DISABLE_UPI_ACCOUNT_TEXT.isDisplayed(),"DO YOU WANT TO DISABLE UPI ACCOUNT Is Not Displayed");
//    }

    public void clickOnNoButton(){
        utils.click(NoButton);
    }
    public void clickOnDOES_AND_DO_NOT() throws InterruptedException {
        utils.click(DOES_AND_DO_NOT);
        Thread.sleep(2000);
        driver.navigate().back();
        Thread.sleep(2000);
        utils.swipeUp();
    }
    public void clickOnWalletSettings() throws InterruptedException {
        utils.click(walletSettingsIcon);
        Thread.sleep(2000);
        driver.navigate().back();
    }

    public void clickOnMyNomineeUpiId() {
        utils.click(myNomineeUpiIdOption);
    }

    public void enterUpiId(String upiId) {
       utils.sendKeys(upiIdInputField,"7380702600@ptyes");
    }

    public void clickOnCloseCrossButton() throws InterruptedException {
         utils.click(closeCrossBtn);
        Thread.sleep(2000);
        driver.navigate().back();
    }

    public void clickOnImageView5() {
       utils.click(imageView5);
     }

    public void clickOnChangeLanguage() {
        utils.click(changeLanguageBtn);
     }
    public void selectHindiLanguage() {
        utils.click(hindiLanguageOption);
    }

    public void clickApplyButton() {
        utils.click(applyButton);
    }

    public void clickOnImageView7(){
        utils.click(imageView7);
    }

    public void clickOnChangeLanguage2() {
        changeLanguageBtn2.click();
    }
    public void selectEnglishLanguage() {
       utils.click(englishLanguageOption);
    }


}
