package com.spicepay.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.apache.poi.ss.formula.functions.T;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.spicepay.driver.MobileUtils;
import org.testng.Assert;

public class IMPS_Page {

    private AppiumDriver driver;
    private MobileUtils utils;

    public IMPS_Page(AppiumDriver driver, MobileUtils utils) {
        this.driver = driver;
        this.utils = utils;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }


    //=========================================================IMPS=======================================================

    @FindBy(xpath = "//android.widget.ImageView[@content-desc='To Beneficiary']")
    public WebElement impsToBeneficiaryButton;

    @FindBy(xpath = "//android.view.View[contains(@content-desc,'A/c:') and contains(@content-desc,'IFSC')]")
    public WebElement impsAlreadyAddedBeneficiary;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.EditText[1]")
    public WebElement impsAmountTextField;

    @FindBy(xpath = "//android.widget.Button[contains(@content-desc, 'IMPS')]/android.view.View/android.view.View")
    public WebElement impsInfoIconMessage;

    @FindBy(xpath = "//android.view.View[@content-desc='If you send money through IMPS, you will be able to send ₹25000']")
    public WebElement impsVerifyInfoIconMessage;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView[1]")
    private WebElement impsEditButton;

    @FindBy(xpath = "//android.widget.Button[contains(@content-desc, 'IMPS')]")
    public WebElement impsRadioButton;

    @FindBy(xpath = "//android.widget.Button[@content-desc='Pay']")
    public WebElement impsPayButton;

    @FindBy(xpath = "//android.view.View[contains(@content-desc, 'Confirm your transaction')]")
    public WebElement verifyImpsConfirmTransactionDetails;

    @FindBy(xpath = "//android.widget.Button[@content-desc='SUBMIT']")
    public WebElement impsSubmitButton;

    @FindBy(xpath = "//android.widget.Button[@content-desc='Cancel']")
    private WebElement cancelButton;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View")
    private WebElement backFromPayBeneficiaryPage;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView")
    private WebElement backFromAddBeneficiaryThroughBankAccountPage;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView")
    private WebElement backFromMyBeneficiaryPage;


    // =============================================== Mobile Number ======================================================

    @FindBy(xpath = "//android.widget.ImageView[@content-desc='Add New']")
    public WebElement addNewButton;

    @FindBy(xpath = "//android.view.View[contains(@content-desc, 'Mobile Number')]")
    public WebElement mobileNumberRadioButton;

    @FindBy(xpath = "//android.widget.Button[@content-desc='Proceed']")
    public WebElement proceedButton;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[1]")
    public WebElement mobileNumberTextField;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[2]")
    public WebElement receiverNameTextField;

    @FindBy(xpath = "//android.view.View[@content-desc='Max: ₹2Lacs']")
    public WebElement verifyMax2Lakhs;

    @FindBy(xpath = "//android.widget.Button[@content-desc='Add Beneficiary']")
    public WebElement addBeneficiaryButton;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView")
    public WebElement backButton;

    @FindBy(xpath = "//android.widget.ImageView[@content-desc='Add New']")
    public WebElement addNewButton2;

    @FindBy(xpath = "//android.widget.Button[@content-desc='Proceed']")
    public WebElement proceedButton2;

    @FindBy(xpath = "//android.view.View[@content-desc='Add Beneficiary through']")
    public WebElement addBeneficiaryThroughText;

    @FindBy(xpath = "//android.widget.EditText")
    private WebElement upiIdTextField;

    @FindBy(xpath = "//android.view.View[@content-desc='₹ 200000']")
    public WebElement maxAmount200K;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView[2]")
    private WebElement secondImageView;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView")
    private WebElement backFromAddBeneficiaryBtn;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView[2]")
    private WebElement spicePayLogo;


    //==================================================UPI ID=================================================
    @FindBy(xpath = "//android.view.View[contains(@content-desc, 'UPI ID') and contains(@content-desc, 'NEW')]")
    public WebElement upiIdRadioButton;

    @FindBy(xpath = "//android.widget.EditText")
    public WebElement enterUpiIdTextField;

    @FindBy(xpath = "//android.view.View[@content-desc='Verify']")
    public WebElement verifyUpiId;

    //=================================================Methods========================================================

    public void clickImpsToBeneficiaryButton() {
        utils.click(impsToBeneficiaryButton);
    }

    public void clickAlreadyAddedImpsBeneficiary() {
        utils.click(impsAlreadyAddedBeneficiary);
    }

    public void enterImpsAmount() throws InterruptedException {
        utils.sendKeys(impsAmountTextField, "100");
        Thread.sleep(2000);
        utils.hideKeyboard();
    }

    public void clickImpsInfoIconMessage() throws InterruptedException {
        utils.click(impsInfoIconMessage);
        Thread.sleep(2000);
        utils.click(impsInfoIconMessage);
    }

    public void getImpsInfoMessage() {
        Assert.assertTrue(impsVerifyInfoIconMessage.isDisplayed(), "message");
    }

    public void clickImpsEditButton() {
        utils.click(impsEditButton);
    }

    public void clickImpsRadioButton() throws InterruptedException {
        utils.click(impsRadioButton);
    }

    public void clickImpsPayButton1() {
        utils.click(impsPayButton);
    }

    public void verifyImpsConfirmTransactionDetails() {
        Assert.assertTrue(verifyImpsConfirmTransactionDetails.isDisplayed(), "IMPS Confirm Transaction Details is not displayed!");

    }

    public void clickImpsSubmitButton() {
        Assert.assertTrue(impsSubmitButton.isDisplayed(), "IMPS Submit Button is not enabled!");
        //impsSubmitButton.click();
    }

    public void clickCancelButton() {
        utils.click(cancelButton);
    }

    public void clickBackFromPayBeneficiaryPage() {
        utils.click(backFromPayBeneficiaryPage);
    }

    public void clickAddNewButton() {
        utils.click(addNewButton);
    }

    public void clickMobileNumberRadioButton() {
        utils.click(mobileNumberRadioButton);
    }

    public void clickProceedButton() {
        utils.click(proceedButton);
    }

    public void enterMobileNumber(String number) {
        utils.sendKeys(mobileNumberTextField, number);
    }

    public void enterReceiverName(String name) throws InterruptedException {
        utils.sendKeys(receiverNameTextField, name);
        Thread.sleep(1000);
        utils.hideKeyboard();
    }

    public void verifyMax2LakhsText() {
        utils.isDisplayed(verifyMax2Lakhs);
    }

    public void clickAddBeneficiaryButton() {
        Assert.assertTrue(addBeneficiaryButton.isDisplayed(), "Add Beneficiary button not displayed!");
        //utils.click(addBeneficiaryButton);
    }

    public void clickBackButton() throws InterruptedException {
        utils.click(backButton);
        Thread.sleep(3000);
    }

    public void clickAddNewButton2() {
        utils.click(addNewButton2);
    }

    public void clickUpiIdRadioButton() {
        utils.click(upiIdRadioButton);
    }

    public void clickProceedButton2() {
        utils.click(proceedButton2);
    }
    public void verifyAddBeneficiaryThrough() {
        Assert.assertTrue(addBeneficiaryThroughText.isDisplayed(), "'Add Beneficiary through' text not displayed!"); }


    public void enterUpiId(String upiId) throws InterruptedException {
        Assert.assertTrue(upiIdTextField.isDisplayed(), "UPI ID field is not visible");
        utils.sendKeys(upiIdTextField, "7380702600@ptyes");
        Thread.sleep(2000);
        driver.navigate().back();
        Thread.sleep(2000);

    }

    public void verifyMaxAmount200K() {
        Assert.assertTrue(maxAmount200K.isDisplayed(), "Max amount ₹2 Lacs is not displayed");
    }
    public void clickBackFromMyBeneficiaryPage() throws InterruptedException {
        Assert.assertTrue(backFromMyBeneficiaryPage.isDisplayed(), "Back button on My Beneficiary page is not displayed!");
        utils.click(backFromMyBeneficiaryPage);
        Thread.sleep(3000);
    }
    public void clickBackFromAddBeneficiaryThroughBankAccountPage() {
         utils.click(backFromAddBeneficiaryBtn);
    }

    public void verifySpicePayLogo() {
        Assert.assertTrue(spicePayLogo.isDisplayed(), "SpicePay logo is NOT displayed on the IMPS page");
    }

    }


