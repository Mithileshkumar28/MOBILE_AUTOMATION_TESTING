package com.spicepay.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.spicepay.driver.MobileUtils;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddMoneyPage {

    private AppiumDriver driver;
    private MobileUtils utils;

    public AddMoneyPage(AppiumDriver driver, MobileUtils utils) {
        this.driver = driver;
        this.utils = utils;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    //================================================= WebElements=============================================================

    @FindBy(xpath = "//android.widget.Button[@content-desc='Add or Withdraw Money']")
    private WebElement addOrWithdrawButton;

    @FindBy(xpath = "//android.widget.EditText")
    private WebElement amountTextField;

    @FindBy(xpath = "//android.widget.Button[contains(@content-desc, '₹')]")
    private WebElement verifyAmount;

    @FindBy(xpath = "//android.widget.Button[@content-desc='Proceed to add']")
    private WebElement proceedToAddButton;

    @FindBy(xpath = "//android.view.View[@content-desc='Choose payment method']")
    private WebElement choosePaymentMethod;

    @FindBy(xpath = "//android.view.View[@content-desc='PAY ONLINE USING']")
    private WebElement payOnlineUsing;

    @FindBy(xpath = "//android.widget.ImageView[contains(@content-desc, 'Credit/Debit Card') or contains(@content-desc, 'Net Banking') or contains(@content-desc, 'UPI App')]")
    private WebElement creditDebitNetbankingUPIApp;

    @FindBy(xpath = "//android.view.View[@content-desc='PAY OFFLINE USING']")
    private WebElement payOfflineUsing;

    @FindBy(xpath = "//android.widget.ImageView[@content-desc='Cash']")
    private WebElement allPaymentOptions;

    @FindBy(xpath = "//android.widget.ImageView[@content-desc='Net Banking']")
    private WebElement netBankingButton;

    @FindBy(xpath = "//android.widget.TextView[@text='Net Banking']")
    private WebElement netBankingButtonAgain;

    @FindBy(xpath = "(//android.view.View[contains(@text,'Airtel Payments Bank')])[1]")
    private WebElement airtelPaymentsBank;

    @FindBy(xpath = "//android.widget.ImageView[contains(@content-desc, 'Credit/Debit Card')]")
    private WebElement creditDebitCardOption;

    @FindBy(xpath = "//android.widget.TextView[@text='Cards (Credit/Debit)']")
    private WebElement cardCreditDebit;

    @FindBy(xpath = "//android.widget.EditText[@resource-id='cardNumber']")
    private WebElement cardNumberTextField;

    @FindBy(xpath = "//android.widget.EditText[@resource-id='cardExpiry']")
    private WebElement expiryNumber;

    @FindBy(xpath = "//android.widget.EditText[@resource-id='cardCvv']")
    private WebElement cvvNumber;

    @FindBy(xpath = "//android.widget.EditText[@resource-id='cardOwnerName']")
    private WebElement nameOnCardTextField;

    @FindBy(xpath = "//android.widget.TextView[@text='UPI']")
    private WebElement anyUPIApp;

    @FindBy(xpath = "//android.widget.TextView[@text='UPI']")
    private WebElement upiButton;

    @FindBy(xpath = "//android.widget.Button[@text='PROCEED']")
    private WebElement proceedButton;

    @FindBy(xpath = "//android.view.View[contains(@resource-id, 'sidebar-backBtn')]")
    private WebElement backFromTotalPaymentPage;

    @FindBy(xpath = "//android.widget.TextView[@text='Cards (Credit/Debit)']")
    private WebElement cardsDebitCreditBtn;

    @FindBy(xpath = "//android.view.View[@resource-id='sidebar-backBtn']/android.view.View/android.widget.Image")
    private WebElement creditDebitBackBtn;

    @FindBy(xpath = "//android.widget.TextView[contains(@text,'Invalid') or contains(@text,'failed')]")
    private WebElement errorMessage;

    @FindBy(xpath = "//android.view.View[@resource-id='sidebar-backBtn']")
    private WebElement sidebarBackBtn;

    @FindBy(xpath = "//android.widget.Button[@text='YES, CANCEL']")
    private WebElement YesCancelButton;

    @FindBy(xpath = "//android.widget.Button")
    private WebElement ChoosePaymentMethodCrossBtn;

    @FindBy(xpath = "//android.widget.ImageView[@content-desc='Back']")
    private WebElement backBtnFromAmountScreen;


    //============================================Action Methods=============================================

    public void clickAddOrWithdrawButton() {
        utils.click(addOrWithdrawButton);
    }

    public void enterAmount() {
        utils.sendKeys(amountTextField, "1");
    }

    public void verifyAmount() {
        utils.isDisplayed(verifyAmount);
    }

    public void clickProceedToAddButton() {
        utils.click(proceedToAddButton);
    }

    public void verifyChoosePaymentMethod() {
        utils.isDisplayed(choosePaymentMethod);
        System.out.println("Chose Payment Method Is Displayed Successfully");
        utils.isDisplayed(payOnlineUsing);
        System.out.println("Pay Online Using Is Displayed Successfully");
        utils.isDisplayed(payOfflineUsing);
        System.out.println("Pay Offline Using Is Displayed Successfully");
        utils.isDisplayed(creditDebitNetbankingUPIApp);
        System.out.println("Credit Debit Net banking UPI App Is Displayed Successfully");
        utils.isDisplayed(allPaymentOptions);
        System.out.println("All Payment Options Is Displayed Successfully");
    }

    public void clickNetBankingButton() {
        utils.click(netBankingButton);
    }

    public void clickNetBankingButtonAgain() throws InterruptedException {
        utils.click(netBankingButtonAgain);
        Thread.sleep(3000);
    }

    public void TapBackFromTotalPaymentPage() {
        utils.click(backFromTotalPaymentPage);
    }

    public void tapBackFromTotalPaymentPage() {
        utils.click(backFromTotalPaymentPage);
    }

    public void tapCardsDebitCreditBtn() {
        utils.click(cardsDebitCreditBtn);
    }

    public void enterCardDetails() {
        utils.sendKeys(cardNumberTextField, "8762379338");
        utils.sendKeys(expiryNumber, "12/27");
        utils.sendKeys(cvvNumber, "023");
        utils.sendKeys(nameOnCardTextField, "Chandan Kumar");
        utils.hideKeyboard();
    }

    public void clickSidebarBackBtn() {
        sidebarBackBtn.click();
    }

    public void clickYesCancelButton() {
        YesCancelButton.click();
        System.out.println("Clicked on YES, CANCEL button");
    }


    public void clickOnBackBtnCreditDebitPage() {
        utils.click(creditDebitBackBtn);
    }

    public void clickChoosePaymentMethodCrossBtn() {
        utils.click(ChoosePaymentMethodCrossBtn);
     }

    public void clickBackBtnFromAmountScreen() {
             backBtnFromAmountScreen.click();
    }

}