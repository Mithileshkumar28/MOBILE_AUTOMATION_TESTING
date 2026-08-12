package com.spicepay.pages;

import com.spicepay.driver.MobileUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class SendMoneyToMobile {

    private AppiumDriver driver;
    private MobileUtils utils;

    public SendMoneyToMobile(AppiumDriver driver, MobileUtils utils) {
        this.driver = driver;
        this.utils = utils;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    // ===================== SEND MONEY → TO MOBILE ===================== //

    @FindBy(xpath = "//android.widget.ImageView[@content-desc='To Mobile']")
    public WebElement toMobileButton;

    @FindBy(xpath = "//android.widget.EditText")
    public WebElement mobileNumberField;

    @FindBy(xpath = "//android.widget.Button[@content-desc='Pay']")
    public WebElement payButton1;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']//android.widget.EditText[1]")
    public WebElement amountField;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']//android.widget.EditText[1]")
    public WebElement amountFieldPay;

    @FindBy(xpath = "//android.view.View[@content-desc='2']")
    private WebElement Pin2;

    @FindBy(xpath = "//android.view.View[@content-desc='6']")
    private WebElement Pin6;

    @FindBy(xpath = "//android.view.View[@content-desc='0']")
    private WebElement Pin0;

    @FindBy(xpath = "//android.view.View[@content-desc='SUBMIT']")
    private WebElement submitButton;

    @FindBy(xpath = "//android.view.View[@content-desc='Money Transferred Successfully']")
    private WebElement MoneyTransferredSuccessfully;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView")
    private WebElement BackBtnFromMoneyTransferredSuccessfullyPage;

    @FindBy(xpath = "//android.widget.ImageView[@content-desc='Close']")
    public WebElement feedbackPopupCloseButton;


    // ===================== METHODS ===================== //

    public void clickToMobileButton() {
         utils.click(toMobileButton);
    }

    public void enterMobileNumber(String number) {
         utils.sendKeys(mobileNumberField, "7380702600");
    }
    public void clickOnPayButton1() {
        utils.click(payButton1);
    }

    public void enterAmountInTextAmountField(String amount) {
         utils.sendKeys(amountField, "1");
    }

    public void enterPIN2600() throws InterruptedException {
        utils.click(Pin2);
        Thread.sleep(1000);
        utils.click(Pin6);
        Thread.sleep(1000);
        utils.click(Pin0);
        Thread.sleep(1000);
        utils.click(Pin0);
        Thread.sleep(1000);
    }

    public void clickOnSubmitButton() {
        utils.click(submitButton);
    }

    public void verifyMoneyTransferredSuccessfullyPage() {
        utils.waitForVisibility(MoneyTransferredSuccessfully);
        Assert.assertTrue(MoneyTransferredSuccessfully.isDisplayed(),"Money Transferred Successfully message not displayed");
    }

    public void clickOnBackBtnFromMoneyTransferredSuccessfullyScreen() {
         utils.click(BackBtnFromMoneyTransferredSuccessfullyPage);
    }

    public void ClickCloseFeedbackPopup() {
        try {
            if (feedbackPopupCloseButton.isDisplayed()) {
                utils.click(feedbackPopupCloseButton);
            }
        } catch (Exception ignored) {
        }
    }
}

