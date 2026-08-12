package com.spicepay.pages;

import com.spicepay.driver.MobileUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SendMoneyToUPI_ID {

    private AppiumDriver driver;
    private MobileUtils utils;

    public SendMoneyToUPI_ID(AppiumDriver driver, MobileUtils utils) {
        this.driver = driver;
        this.utils = utils;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    //========================================LOCATORS====================================================

    @FindBy(xpath = "//android.widget.ImageView[@content-desc='To UPI ID']")
    private WebElement toUpiIdButton;

    @FindBy(xpath = "//android.view.View[@content-desc='Send money using  UPI ID']")
    private WebElement verifySendMoneyUsingUPI_ID;

    @FindBy(xpath = "//android.widget.ImageView[@content-desc='Help']")
    private WebElement HelpIcon;

    @FindBy(xpath = "//android.view.View[contains(@content-desc, '7380702600')]")
    private WebElement verifyUPI_ID;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View[1]/android.view.View/android.widget.ImageView[1]")
    private WebElement helpNeedCrossBtn;

    @FindBy(xpath = "//android.widget.EditText")
    public WebElement upiFieldText;

    @FindBy(xpath = "//android.widget.Button[@content-desc='Confirm']")
    public WebElement confirmButton;

    @FindBy(xpath = "//android.widget.Button[@content-desc='Pay']")
    private WebElement PayButton;

    @FindBy(xpath = "//android.widget.Button[@content-desc='Pay']")
    public WebElement UPI_Id_PayBtn;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[1]")
    private WebElement enterAmountOnUPI_Id;

    @FindBy(xpath = "//android.view.View[@content-desc='2']")
    private WebElement Pin_2;

    @FindBy(xpath = "//android.view.View[@content-desc='6']")
    private WebElement Pin_6;

    @FindBy(xpath = "//android.view.View[@content-desc='0']")
    private WebElement Pin_0;

    @FindBy(xpath = "//android.view.View[@content-desc='SUBMIT']")
    private WebElement SubmitButton;

    @FindBy(xpath = "//android.view.View[@content-desc='Money Transferred Successfully']")
    private WebElement MoneyTransferred_Successfully;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView")
    private WebElement BackBtnFromMoneyTransferred_SuccessfullyPage;

//=====================================================METHODS====================================================


    public void clickToUPIID() {
        utils.click(toUpiIdButton);
    }

    public boolean verifySendMoneyUPIIDScreen() {
        return verifySendMoneyUsingUPI_ID.isDisplayed();
    }

    public void enterUPIID(String upiId) {
        utils.sendKeys(upiFieldText, "7380702600@ptyes");
    }




    public void clickConfirmBtn() {
        utils.click(confirmButton);
    }

    public void clickOnPayButton(){
        utils.click(PayButton);
    }

    public void enterAmount(String amount) {
        utils.sendKeys(enterAmountOnUPI_Id, amount);
    }

    public void clickPayBtn() {
        utils.click(UPI_Id_PayBtn);
    }

    public void enterUpiPin() throws InterruptedException {
        utils.click(Pin_2);
        utils.click(Pin_6);
        utils.click(Pin_0);
        utils.click(Pin_0);
        Thread.sleep(2000);
     }

    public void clickSubmitButton() {
        utils.click(SubmitButton);
    }


    public boolean verifyMoneyTransferredSuccess() {
        return MoneyTransferred_Successfully.isDisplayed();
    }

    public void clickBackBtnFromSuccessPage() {
        utils.click(BackBtnFromMoneyTransferred_SuccessfullyPage);
    }

}