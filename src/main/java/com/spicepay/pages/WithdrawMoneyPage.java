package com.spicepay.pages;

import com.spicepay.driver.MobileUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import static com.spicepay.driver.MobileUtils.driver;

public class WithdrawMoneyPage {

    private AppiumDriver driver;
    private MobileUtils utils;

    public WithdrawMoneyPage(AppiumDriver driver, MobileUtils utils) {
        this.driver = driver;
        this.utils = utils;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @FindBy(xpath = "//android.widget.Button[@content-desc='Add or Withdraw Money']")
    private WebElement addOrWithdrawMoneyBtn;

    @FindBy(xpath = "//android.view.View[contains(@content-desc, 'Withdraw Money')]")
    private WebElement withdrawMoneyBtn;

    @FindBy(xpath = "(//android.widget.ImageView[@content-desc='Withdraw Cash'])[1]")
    private WebElement withdrawCashBtn;

    @FindBy(xpath = "//android.widget.EditText")
    private WebElement withdrawAmountField;

    @FindBy(xpath = "//android.view.View[@content-desc='Monthly cash withdrawal limit is ₹10000.0.']")
    private WebElement monthlyWithdrawalLimit;

    @FindBy(xpath = "//android.widget.Button[@content-desc='Generate QR for Rs. 100']")
    private WebElement generateQrText;

    @FindBy(xpath = "//android.widget.ImageView")
    private WebElement amountPageCloseButton;

    @FindBy(xpath = "//android.widget.ImageView[@content-desc='Help']")
    private WebElement helpIcon;

    @FindBy(xpath = "//android.widget.Button[@content-desc='Having Issues?']")
    private WebElement havingIssuesButton;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView")
    private WebElement helpBackButton;


    //=============================================== ACTION METHODS ============================================================

    public void clickAddOrWithdrawMoney() {
        utils.click(addOrWithdrawMoneyBtn);
    }

    public void clickWithdrawMoneyButton() {
        utils.click(withdrawMoneyBtn);
    }

    public void clickWithdrawCashButton() {
        utils.click(withdrawCashBtn);
    }

    public void enterWithdrawAmount(String amount) {
        utils.sendKeys(withdrawAmountField, amount);
    }

    public void isMonthlyLimitDisplayed() {
        Assert.assertTrue(monthlyWithdrawalLimit.isDisplayed(),"Monthly withdrawal limit text not displayed!");
     }

    public void isGenerateQrDisplayed() {
        Assert.assertTrue(generateQrText.isDisplayed(),"Generate QR text not displayed!");
     }

    public void closeAmountPage() {
        utils.click(amountPageCloseButton);
    }

    public void clickHelpIcon() {
        utils.click(helpIcon);
    }

    public void verifyHavingIssuesButton() {
        Assert.assertTrue(havingIssuesButton.isDisplayed(),"Having Issues button not displayed!");
    }

     public void clickBackFromHelpPage() {
        utils.click(helpBackButton);
    }

}
