package com.spicepay.pages;

import com.spicepay.driver.MobileUtils;
 import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class SendMoneyToBankPage {

    private AppiumDriver driver;
    private MobileUtils utils;

    public SendMoneyToBankPage(AppiumDriver driver, MobileUtils utils) {
        this.driver = driver;
        this.utils = utils;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    //=============================================== Send Money to Bank ====================================================

    @FindBy(xpath = "//android.widget.ImageView[starts-with(@content-desc,'To Bank')]")
    public WebElement toBankAccountButton;

    @FindBy(xpath = "(//android.widget.EditText)[1]")
    public WebElement accountNumberField;

    @FindBy(xpath = "(//android.widget.EditText)[2]")
    public WebElement reEnterAccountNumberField;

    @FindBy(xpath = "(//android.widget.EditText)[3]")
    public WebElement ifscCodeField;

    @FindBy(xpath = "(//android.widget.EditText)[4]")
    public WebElement recipientNameField;

    @FindBy(xpath = "//android.widget.Button[@content-desc='Send Money']")
    public WebElement sendMoneyButton;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.EditText[1]")
    public WebElement transferAmountField;

    @FindBy(xpath = "//android.widget.Button[@content-desc='Pay']")
    private WebElement payButton;

    @FindBy(xpath = "//android.view.View[@content-desc='2']")
    private WebElement Pin2;

    @FindBy(xpath = "//android.view.View[@content-desc='6']")
    private WebElement Pin6;

    @FindBy(xpath = "//android.view.View[@content-desc='0']")
    private WebElement Pin0;

    @FindBy(xpath = "//android.view.View[@content-desc='SUBMIT']")
    private WebElement submitButton;

    @FindBy(xpath = "//android.view.View[@content-desc='Money Transferred Successfully']")
    private WebElement MoneyTransferredSuccessfullyBank;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView")
    private WebElement BackBtnFromMoneyTransferredSuccessfullyPage1;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.ImageView[1]")
    public WebElement feedbackPopupCloseButton;


    //=============================================METHODS=======================================================

    public void clickToBankAccount() {
        utils.waitForVisibility(toBankAccountButton);
        utils.click(toBankAccountButton);
    }

    public void enterAccountNumber() {
        utils.waitForVisibility(accountNumberField);
        utils.sendKeys(accountNumberField, "50100691494585");
    }

    public void enterReAccountNumber() {
        utils.waitForVisibility(reEnterAccountNumberField);
        utils.sendKeys(reEnterAccountNumberField, "50100691494585");
    }

    public void enterIFSCCode() {
        utils.waitForVisibility(ifscCodeField);
        utils.sendKeys(ifscCodeField, "HDFC0004998");
    }

    public void enterRecipientName() {
        utils.waitForVisibility(recipientNameField);
        utils.sendKeys(recipientNameField, "Chandan Kumar");
    }

    public void hideKeyboard() {
        utils.hideKeyboard();
    }

    public void clickSendMoneyButton() {
        utils.waitForVisibility(sendMoneyButton);
        utils.click(sendMoneyButton);
    }

    public void enterTransferAmount() throws InterruptedException {
        Thread.sleep(3000);
        utils.waitForVisibility(transferAmountField);
        utils.sendKeys(transferAmountField, "1");
        Thread.sleep(2000);
        utils.hideKeyboard();
    }

    public void clickOnPayButton(){
        utils.click(payButton);
    }

    public void clickOnPassword(){
        utils.click(Pin2);
        utils.click(Pin6);
        utils.click(Pin0);
        utils.click(Pin0);
    }

    public void clickOnSubmitButton(){
        utils.click(submitButton);
    }

    public void verifyMoneyTransferredSuccessfully() {
        Assert.assertTrue(MoneyTransferredSuccessfullyBank.isDisplayed(), "Money Transferred Successfully message is not displayed");
    }

        public void clickOnBackBtnFromMoneyTransferredSuccessfullyPage() {
            utils.click(BackBtnFromMoneyTransferredSuccessfullyPage1);
        }

    public void closeFeedbackPopup() {
        try {
            if (feedbackPopupCloseButton.isDisplayed()) {
                utils.click(feedbackPopupCloseButton);
                 System.out.println("Feedback popup closed successfully.");
            }
        } catch (Exception e) {
            System.out.println("Feedback popup was not displayed, skipping close action.");
         }
    }

}