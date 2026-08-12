package com.spicepay.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.spicepay.driver.MobileUtils;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class RaiseComplaintPage {

    private AppiumDriver driver;
    private MobileUtils utils;
    private WebDriverWait wait;

    public RaiseComplaintPage(AppiumDriver driver, MobileUtils utils) {
        this.driver = driver;
        this.utils = utils;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));

    }

     // =========================================== LOCATORS ====================================================

    public static final By PASSBOOK_IMAGE = By.xpath("//android.widget.ImageView[@content-desc='Passbook']");
    public static final By FIRST_TRANSACTION = AppiumBy.accessibilityId("Nikita Pal\n9887013882@ptsbi\n16 May 2025 | 10:37 AM\nStatus : \nSuccess\n- ₹ 1.0\nBalance : ₹8.0");
    public static final By PAYMENT_SUCCESS_LABEL = By.xpath("//android.view.View[@content-desc='Payment Successful']");
    public static final By HAVING_ISSUES_ICON = By.xpath("//android.widget.ImageView[@content-desc='Having Issues?']");
    public static final By VIEW_ALL_TICKETS = By.xpath("//android.view.View[@content-desc='View All Tickets']");
    public static final By BACK_BUTTON = By.xpath("//android.widget.ImageView");
    public static final By HEADER_NEED_HELP = By.xpath("//android.view.View[@content-desc='Need Help']");

    @FindBy(xpath = "//android.view.View[@content-desc='I did not do this transaction']")
    private WebElement optionDidNotDo;

    @FindBy(xpath = "//android.view.View[@content-desc='I have been billed multiple times for the same transaction']")
    private WebElement optionBilledMultiple;

    @FindBy(xpath = "//android.view.View[@content-desc='I still have not received my refund']")
    private WebElement optionNoRefund;

    @FindBy(xpath = "//android.view.View[@content-desc='Money got debited from my account, but merchant did not receive payment']")
    private WebElement optionMerchantNotReceived;

    public static final By RAISE_DISPUTE_BUTTON = By.xpath("//android.widget.Button[@content-desc='Raise Dispute']");
    public static final By DISPUTE_OKAY_BUTTON = By.xpath("//android.widget.Button[@content-desc='Okay']");

    public static final By TRANSACTION_LIST = By.xpath("//android.widget.ImageView[contains(@content-desc, 'Status')]");

    public static final By SUCCESS_TOAST = AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.Toast\")");

    public static final By ERROR_MESSAGE = By.xpath("//android.view.View[contains(@content-desc, 'Error') or contains(@content-desc, 'failed')]");

    public static final By COMPLAINT_STATUS = By.xpath("//android.view.View[@content-desc='Complain Status']");
    public static final By COMPLAINT_RAISED = By.xpath("//*[contains(@content-desc,'RAISED') or contains(@text,'RAISED')]");



     // ============================================== GENERIC UTILS ==========================================================

    private void click(By locator) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
        } catch (Exception e) {
            System.out.println("Unable to click: " + locator + " -> " + e.getMessage());
        }
    }

    public boolean isElementPresent(By locator) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.presenceOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void swipeUp() {
        try {
            Dimension size = driver.manage().window().getSize();

            HashMap<String, Object> params = new HashMap<>();
            params.put("left", 0);
            params.put("top", 0);
            params.put("width", size.width);
            params.put("height", size.height);
            params.put("direction", "up");
            params.put("percent", 1.0);

            ((JavascriptExecutor) driver).executeScript("mobile: swipeGesture", params);
            System.out.println("Swipe up completed");

        } catch (Exception e) {
            System.out.println("Swipe error: " + e.getMessage());
        }
    }


     // ==========================================SIMPLE ACTIONS ========================================================

    public void clickPassbookImage() {
        click(PASSBOOK_IMAGE);
    }

    public void clickHavingIssuesIcon() {
        click(HAVING_ISSUES_ICON);
    }

    public void clickViewAllTickets() {
        click(VIEW_ALL_TICKETS);
    }

    public void clickBackButton() {
        click(BACK_BUTTON);
    }

    public void clickDisputeOkayButton() {
        click(DISPUTE_OKAY_BUTTON);
    }

    public void clickFirstTransaction() {
        click(FIRST_TRANSACTION);
    }

    public void selectReason(String reason) {
        switch (reason.trim()) {
            case "I did not do this transaction":
               utils.click(optionDidNotDo);
                break;

            case "I have been billed multiple times for the same transaction":
                utils.click(optionBilledMultiple);
                break;

            case "I still have not received my refund":
                utils.click(optionNoRefund);
                break;

            case "Money got debited from my account, but merchant did not receive payment":
                utils.click(optionMerchantNotReceived);
                break;

            default:
                throw new IllegalArgumentException("Invalid complaint reason: " + reason);
        }
    }

     // ===================================================== VALIDATIONS ==================================================

    public boolean isHeaderDisplayed() {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(30))
                    .until(ExpectedConditions.visibilityOfElementLocated(HEADER_NEED_HELP))
                    .isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isPaymentSuccessMessageDisplayed() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.presenceOfElementLocated(PAYMENT_SUCCESS_LABEL));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isRaiseDisputeEnabled() {
        try {
            return wait.until(ExpectedConditions.presenceOfElementLocated(RAISE_DISPUTE_BUTTON)).isEnabled();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isSuccessToastDisplayed() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(10));
            return shortWait.until(ExpectedConditions.or(
                    ExpectedConditions.presenceOfElementLocated(SUCCESS_TOAST),
                    ExpectedConditions.textToBePresentInElementLocated(By.xpath("//*[contains(@text,'DISPUTE RAISED SUCCESSFULLY!')]"), "DISPUTE RAISED SUCCESSFULLY!"),
                    ExpectedConditions.textToBePresentInElementLocated(By.xpath("//*[contains(@text,'Your complaint reference number')]"), "Your complaint reference number")));
        } catch (TimeoutException e) {
            return driver.getPageSource().contains("DISPUTE RAISED SUCCESSFULLY!") || driver.getPageSource().contains("Your complaint reference number");
        }
    }

    public boolean isErrorDisplayed() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            return shortWait.until(ExpectedConditions.or(ExpectedConditions.presenceOfElementLocated(ERROR_MESSAGE), ExpectedConditions.textToBePresentInElementLocated(By.xpath("//*[contains(@text,'Error')]"), "Error"), ExpectedConditions.textToBePresentInElementLocated(By.xpath("//*[contains(@text,'failed')]"), "failed")));
        } catch (TimeoutException e) {
            return driver.getPageSource().contains("Error") ||
                    driver.getPageSource().contains("failed");
        }
    }

    public boolean isComplaintStatusRaised() {
        try {
            if (isElementPresent(COMPLAINT_RAISED)) return true;
            return driver.getPageSource().contains("RAISED");
        } catch (Exception e) {
            return false;
        }
    }

     // ================================================== COMPLAINT FLOW ========================================================

    public List<WebElement> getAllTransactions() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(TRANSACTION_LIST));
            List<WebElement> txns = driver.findElements(TRANSACTION_LIST);
            System.out.println("Transactions loaded: " + txns.size());
            return txns;
        } catch (Exception e) {
            System.out.println("Failed loading transactions: " + e.getMessage());
            return new ArrayList<>();
        }
    }


    public boolean navigateThroughSuccessfulTransactionsForComplaint() {
        try {
            int index = 0;
            int max = 10;

            while (index < max) {

                List<WebElement> txnList = driver.findElements(TRANSACTION_LIST);
                if (index >= txnList.size()) break;
                WebElement txn = txnList.get(index);
                txn.click();
                Thread.sleep(2000);
                if (isPaymentSuccessMessageDisplayed()) {

                    swipeUp();
                    Thread.sleep(1500);
                    if (isElementPresent(HAVING_ISSUES_ICON)) {

                        clickHavingIssuesIcon();
                        Thread.sleep(2000);

                        if (isComplaintStatusRaised()) {
                            driver.navigate().back();
                            Thread.sleep(1000);
                            driver.navigate().back();
                            Thread.sleep(1000);
                            index++;
                        } else {
                            return true; // Found new complaint screen
                        }

                    } else {
                        driver.navigate().back();
                        index++;
                    }

                } else {
                    driver.navigate().back();
                    index++;
                }
            }
            return false;
        } catch (Exception e) {
            System.out.println("Error navigateThroughSuccessfulTransactionsForComplaint: " + e.getMessage());
            return false;
        }
    }

}













































//
//    // ================================================== Locators ============================================================
//
//    @FindBy(xpath = "//android.widget.ImageView[@content-desc='Passbook']")
//    private WebElement passbookImage;
//
//    @FindBy(xpath = "(//android.widget.ImageView[contains(@content-desc, 'Success')])[1]")
//    private WebElement firstTransaction;
//
//    @FindBy(xpath = "//android.view.View[@content-desc='Payment Successful']")
//    private WebElement paymentSuccessLabel;
//
//    @FindBy(xpath = "//android.widget.ImageView[@content-desc='Having Issues?']")
//    private WebElement havingIssuesIcon;
//
//    @FindBy(xpath = "//android.view.View[@content-desc='View All Tickets']")
//    private WebElement viewAllTickets;
//
//    @FindBy(xpath = "//android.widget.ImageView")
//    private WebElement backButton;
//
//    @FindBy(xpath = "//android.view.View[@content-desc='Need Help']")
//    private WebElement headerNeedHelp;
//
//    @FindBy(xpath = "//android.view.View[@content-desc='I did not do this transaction']")
//    private WebElement optionDidNotDo;
//
//    @FindBy(xpath = "//android.view.View[@content-desc='I have been billed multiple times for the same transaction']")
//    private WebElement optionBilledMultiple;
//
//    @FindBy(xpath = "//android.view.View[@content-desc='I still have not received my refund']")
//    private WebElement optionNoRefund;
//
//    @FindBy(xpath = "//android.view.View[@content-desc='Money got debited from my account, but merchant did not receive payment']")
//    private WebElement optionMerchantNotReceived;
//
//    @FindBy(xpath = "//android.widget.Button[@content-desc='Raise Dispute']")
//    private WebElement raiseDisputeButton;
//
//    @FindBy(xpath = "//android.widget.Button[@content-desc='Okay']")
//    private WebElement disputeOkayButton;
//
//    @FindBy(xpath = "//android.widget.ImageView[contains(@content-desc, 'Status')]")
//    private List<WebElement> transactionList;
//
//    @FindBy(xpath = "//*[contains(@content-desc,'RAISED') or contains(@text,'RAISED')]")
//    private WebElement complaintRaised;
//
//    @FindBy(xpath = "//android.view.View[@content-desc='Complain Status']")
//    private WebElement complaintStatus;
//
//    @FindBy(xpath = "//android.widget.Toast")
//    private WebElement successToast;
//
//    @FindBy(xpath = "//*[contains(@content-desc,'Error') or contains(@content-desc,'failed')]")
//    private WebElement errorMessage;
//
//    // ======================================================== Actions ========================================================
//







//    public void clickPassbookImage() {
//        utils.click(passbookImage);
//    }
//
//    public void clickFirstTransaction() {
//        utils.click(firstTransaction);
//    }
//
//    public void isPaymentSuccessMessageDisplayed() {
//        Assert.assertTrue(paymentSuccessLabel.isDisplayed(), "Payment Success Label Is not Displayed");
//    }
//
//    public void clickHavingIssuesIcon() throws InterruptedException {
//        utils.swipeUp();
//        Thread.sleep(2000);
//        utils.click(havingIssuesIcon);
//    }
//
//    public void clickViewAllTickets() {
//        utils.click(viewAllTickets);
//    }
//
//    public void clickBackButton() {
//        utils.click(backButton);
//    }
//
//    public void isHeaderDisplayed() {
//        Assert.assertTrue(headerNeedHelp.isDisplayed(), "Header Need help is Not Displayed");
//    }
//
//    public void selectReasonDidNotDo() {
//        utils.click(optionDidNotDo);
//    }
//
//    public void selectReasonBilledMultiple() {
//        utils.click(optionBilledMultiple);
//    }
//
//    public void selectReasonNoRefund() {
//        utils.click(optionNoRefund);
//    }
//
//    public void selectReasonMerchantNotReceived() {
//        utils.click(optionMerchantNotReceived);
//    }
//
//    public boolean isRaiseDisputeEnabled() {
//        return raiseDisputeButton.isEnabled();
//    }
//
//    public void clickRaiseDispute() {
//        if (isRaiseDisputeEnabled()) {
//            utils.click(raiseDisputeButton);
//        }
//    }
//
//    public void clickDisputeOkayButton() {
//        utils.click(disputeOkayButton);
//    }

//    public boolean isSuccessToastDisplayed() {
//        try {
//            wait.until(ExpectedConditions.or(
//                    ExpectedConditions.presenceOfElementLocated(By.xpath("//*[contains(@text,'DISPUTE RAISED SUCCESSFULLY!')]")),
//                    ExpectedConditions.presenceOfElementLocated(By.xpath("//*[contains(@text,'Your complaint reference number')]"))));
//            return true;
//        } catch (Exception e) {
//            return false;
//        }


//    public boolean isErrorDisplayed() {
//        try {
//            return wait.until(ExpectedConditions.or(
//                    ExpectedConditions.presenceOfElementLocated(By.xpath("//*[contains(@text,'Error')]")),
//                    ExpectedConditions.presenceOfElementLocated(By.xpath("//*[contains(@text,'failed')]"))
//            )) != null;
//        } catch (Exception e) {
//            return false;
//        }
//    }
//
//    public List<WebElement> getAllTransactions() {
//        return transactionList;
//    }
//
//    public void swipeUp() {
//        Dimension size = driver.manage().window().getSize();
//        HashMap<String, Object> params = new HashMap<>();
//        params.put("left", 0);
//        params.put("top", 0);
//        params.put("width", size.width);
//        params.put("height", size.height);
//        params.put("direction", "up");
//        params.put("percent", 1.0);
//        ((JavascriptExecutor) driver).executeScript("mobile: swipeGesture", params);
//    }
//
//    public boolean swipeUpToRevealHavingIssuesIcon(int maxSwipes) {
//        for (int i = 0; i < maxSwipes; i++) {
//            swipeUp();
//            if (havingIssuesIcon.isDisplayed()) {
//                return true;
//            }
//        }
//        return false;
//    }
//
//    public boolean isComplaintStatusRaised() {
//        return complaintRaised.isDisplayed();
//    }
//
//    public void selectReasonByName(String reasonName) {
//        switch (reasonName.toLowerCase()) {
//            case "i did not do this transaction":
//                selectReasonDidNotDo();
//                break;
//            case "i have been billed multiple times for the same transaction":
//                selectReasonBilledMultiple();
//                break;
//            case "i still have not received my refund":
//                selectReasonNoRefund();
//                break;
//            case "money got debited from my account, but merchant did not receive payment":
//                selectReasonMerchantNotReceived();
//                break;
//            default:
//                selectReasonDidNotDo();
//        }
//    }
//
//}
