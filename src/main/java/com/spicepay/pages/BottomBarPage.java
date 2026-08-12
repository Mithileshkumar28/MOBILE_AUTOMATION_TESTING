 package com.spicepay.pages;

import com.spicepay.driver.MobileUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

 public class BottomBarPage {

    private AppiumDriver driver;
    private MobileUtils utils;

    public BottomBarPage(AppiumDriver driver, MobileUtils utils) {
        this.driver = driver;
        this.utils = utils;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    // ================= LOCATORS =================

    // Main Locators
    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.ImageView[1]")
    private WebElement myCardBtn;

    @FindBy(xpath = "//android.view.View[@content-desc='Show My QR']")
    private WebElement showMyQrBtn;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.ImageView[2]")
    public WebElement verifyQrImage;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView[1]")
    private WebElement qrImageBackBtn;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[4]/android.view.View/android.widget.ImageView")
    private WebElement mobileNoTextField;

    @FindBy(xpath = "//android.widget.EditText")
    private WebElement enterMobileNumber;

    @FindBy(xpath = "//android.widget.Button[@content-desc='Pay']")
    private WebElement payBtn;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[1]")
    private WebElement amountInputField;

    @FindBy(xpath = "//android.widget.Button[@content-desc='Pay']")
    private WebElement payButton;

    @FindBy(xpath = "//android.view.View[@content-desc='2']")
    private WebElement button2;

    @FindBy(xpath = "//android.view.View[@content-desc='6']")
    private WebElement button6;

    @FindBy(xpath = "//android.view.View[@content-desc='0']")
    private WebElement button0;

    @FindBy(xpath = "//android.view.View[@content-desc='SUBMIT']")
    private WebElement submitButton;

    @FindBy(xpath = "//android.view.View[@content-desc='Money Transferred Successfully']")
    private WebElement successMessage;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView")
    private WebElement backButtonAfterSuccess;



    // =============== GENERIC METHODS ===============

    public void clickMyCardBtn(){
        utils.click(myCardBtn);
    }
    public void clickOnShowMyQrBtn(){
        utils.click(showMyQrBtn);
    }

     public void verifyQrCodeImage() {
         Assert.assertTrue(verifyQrImage.isDisplayed(), "QR Image is not visible!");
     }
     public void clickOnBackBtnQrImagePage() {
         utils.click(qrImageBackBtn);
     }

     public void clickOnMobileNoTextField() {
        utils.click(mobileNoTextField);
     }

     public void enterMobileNumber() throws InterruptedException {
         utils.click(enterMobileNumber);
         Thread.sleep(2000);
          utils.sendKeys(enterMobileNumber,"7380702600");
     }

     public void clickPayBtn() {
         utils.click(payButton);
     }

     public void enterAmount(String amount) {
          utils.sendKeys(amountInputField,amount);
     }

     public void clickOnPayButton() {
         utils.click(payButton);
     }

     public void enterThePassword() {
         utils.click(button2);
         utils.click(button6);
         utils.click(button0);
         utils.click(button0);

     }
     public void clickOnSubmitButton() {
         utils.click(submitButton);
     }

     public void verifyMoneyTransferredSuccessfullyMessage() {
         Assert.assertTrue(successMessage.isDisplayed(), "Money Transferred Successfully message is not visible!");
     }

     public void clickBackFromSuccessMessage() {
        utils.click(backButtonAfterSuccess);
     }
  }