package com.spicepay.pages;

import com.spicepay.driver.MobileUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class PassbookPage {

    //private final MobileUtils utils = new MobileUtils();

    private AppiumDriver driver;
    private MobileUtils utils;

    public PassbookPage(AppiumDriver driver, MobileUtils utils) {
        this.driver = driver;
        this.utils = utils;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    //=================================================Passbook Main Elements==============================================//

    @FindBy(xpath = "//android.widget.ImageView[@content-desc='Passbook']")
    public WebElement passbookImage;

    @FindBy(xpath = "//android.widget.ImageView[@content-desc='Filter Status']")
    public WebElement filterStatus;

    @FindBy(xpath = "//android.widget.RadioButton[@content-desc='Success']")
    public WebElement successRadioButton;

    @FindBy(xpath = "//android.widget.RadioButton[@content-desc='Fail']")
    public WebElement failRadioButton;

    @FindBy(xpath = "//android.widget.RadioButton[@content-desc='Pending']")
    public WebElement pendingRadioButton;

    @FindBy(xpath = "//android.widget.Button[@content-desc='Apply Filter']")
    public WebElement applyFilterButton;

    @FindBy(xpath = "//android.widget.Button[@content-desc='Clear']")
    public WebElement clearFilterButton;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.ImageView[1]")
    public WebElement passbookBackButton;

    //====================================================Status Step Labels========================================================//

    @FindBy(xpath = "//android.widget.ImageView[contains(@content-desc, 'Payment initiated')]")
    public WebElement paymentInitiatedLabel;

    @FindBy(xpath = "//android.widget.ImageView[contains(@content-desc, 'Money debited')]")
    public WebElement moneyDebitedLabel;

    @FindBy(xpath = "//android.widget.ImageView[contains(@content-desc, 'Money sent')]")
    public WebElement moneySentLabel;

    //========================================================Timestamp Elements================================================================//

    @FindBy(xpath = "//android.widget.ImageView[contains(@content-desc, 'Payment initiated')]")
    public WebElement paymentInitiatedTimestamp;

    @FindBy(xpath = "//android.widget.ImageView[contains(@content-desc, 'Money debited from wallet')]")
    public WebElement moneyDebitedTimestamp;

    @FindBy(xpath = "//android.widget.ImageView[contains(@content-desc, 'Money sent to receiver')]")
    public WebElement moneySentTimestamp;

    //======================================================Payment Details================================================================//

    @FindBy(xpath = "//android.view.View[@content-desc='Customer Mobile']/following-sibling::android.view.View[1]")
    public WebElement customerMobile;

    @FindBy(xpath = "//android.view.View[@content-desc='Transaction ID']/following-sibling::android.view.View[1]")
    public WebElement transactionID;

    //=====================================================First Transaction Success========================================================//

    @FindBy(xpath = "(//android.widget.ImageView[contains(@content-desc, 'Success')])[1]")
    public WebElement firstTransaction;

    // ------------------ Payment Success Label ------------------ //

    @FindBy(xpath = "//android.view.View[@content-desc='Payment Successful']")
    public WebElement paymentSuccessLabel;

    @FindBy(xpath = "(//android.view.View[@clickable='false']//android.widget.ImageView)[1]")
    private WebElement passbookDetailsBackButton;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView[2]")
    private WebElement spicePayLogo;


    // =================================== // CLICK METHODS============================================

    public void clickPassbookImage() {
        utils.click(passbookImage);
    }
    public boolean isPassbookDisplayed() {
        return passbookImage.isDisplayed();
    }

    public void clickFilterStatus() {
        utils.click(filterStatus);
    }

    public void clickSuccessFilter() {
        utils.click(successRadioButton);
    }

    public void clickFailFilter() {
        utils.click(failRadioButton);
    }

    public void clickPendingFilter() {
        utils.click(pendingRadioButton);
    }

    public void clickApplyFilterButton() {
        utils.click(applyFilterButton);
    }

    public void clickClearFilterButton() {
        utils.click(clearFilterButton);
    }

    public void clickPassbookBackButton() {
        utils.click(passbookBackButton);
    }

    public void clickFirstTransaction() {
        utils.click(firstTransaction);
    }


// ==========================//GET TEXT METHODS===========================================

    public String getPaymentInitiatedTime() {
        return paymentInitiatedTimestamp.getAttribute("content-desc");
    }

    public String getMoneyDebitedTime() {
        return moneyDebitedTimestamp.getAttribute("content-desc");
    }

    public String getMoneySentTime() {
        return moneySentTimestamp.getAttribute("content-desc");
    }

    public String getCustomerMobile() {
        return customerMobile.getAttribute("content-desc");
    }

    public String getTransactionID() {
        return transactionID.getAttribute("content-desc");
    }


// ==========================VERIFY LABELS===========================================

    public boolean verifyPaymentInitiatedLabelDisplayed() {
        try {
            utils.waitForVisibility(paymentInitiatedLabel);
            return paymentInitiatedLabel.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean verifyMoneyDebitedLabelDisplayed() {
        try {
            utils.waitForVisibility(moneyDebitedLabel);
            return moneyDebitedLabel.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean verifyMoneySentLabelDisplayed() {
        try {
            utils.waitForVisibility(moneySentLabel);
            return moneySentLabel.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // ===========================VERIFY TIMESTAMPS==========================================

    public boolean verifyPaymentInitiatedTimestamp() {
        try {
            return !getPaymentInitiatedTime().trim().isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean verifyMoneyDebitedTimestamp() {
        try {
            return !getMoneyDebitedTime().trim().isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean verifyMoneySentTimestamp() {
        try {
            return !getMoneySentTime().trim().isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

// ============================VERIFY CUSTOMER MOBILE=========================================

    public boolean verifyCustomerMobileVisible() {
        try {
            utils.waitForVisibility(customerMobile);
            return customerMobile.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean verifyCustomerMobileValue() {
        try {
            return !getCustomerMobile().trim().isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

// ============================VERIFY TRANSACTION ID=========================================

    public boolean verifyTransactionIDVisible() {
        try {
            utils.waitForVisibility(transactionID);
            return transactionID.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean verifyTransactionIDValue() {
        try {
            return !getTransactionID().trim().isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

// =======================================MASTER VALIDATION METHOD (Optional)========================================

    public boolean verifyAllTransactionDetails() {
        try {
            // Labels
            Assert.assertTrue(verifyPaymentInitiatedLabelDisplayed());
            Assert.assertTrue(verifyMoneyDebitedLabelDisplayed());
            Assert.assertTrue(verifyMoneySentLabelDisplayed());

            // Timestamps
            Assert.assertTrue(verifyPaymentInitiatedTimestamp());
            Assert.assertTrue(verifyMoneyDebitedTimestamp());
            Assert.assertTrue(verifyMoneySentTimestamp());

            // Customer Mobile
            Assert.assertTrue(verifyCustomerMobileVisible());
            Assert.assertTrue(verifyCustomerMobileValue());

            // Transaction ID
            Assert.assertTrue(verifyTransactionIDVisible());
            Assert.assertTrue(verifyTransactionIDValue());

            return true;

        } catch (Exception e) {
            return false;
        }
    }

    public void clickPassbookDetailsBackButton() throws InterruptedException {
        utils.click(passbookDetailsBackButton);
        Thread.sleep(4000);
        driver.navigate().back();
    }

    public void verifySpicePayLogo() throws InterruptedException {
         Assert.assertTrue(spicePayLogo.isDisplayed(),"SpicePay Logo Is Not Displayed");
         Thread.sleep(5000);
    }

}