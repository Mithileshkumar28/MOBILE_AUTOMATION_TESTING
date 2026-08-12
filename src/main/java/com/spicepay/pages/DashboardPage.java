package com.spicepay.pages;

import com.spicepay.driver.MobileUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage  {

    private AppiumDriver driver;
	private MobileUtils utils;

    // ---------------- Constructor ----------------
    public DashboardPage(AppiumDriver driver, MobileUtils utils) {
        this.driver = driver;
        this.utils = utils;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    // ---------------- Elements ----------------
    @FindBy(xpath = "//android.widget.Button[@content-desc='Add or Withdraw Money']")
    private WebElement addOrWithdrawButton;

    @FindBy(xpath = "//android.widget.ImageView[@content-desc='Back']")
    private WebElement BackBtnFromAddMoneyPage;

    @FindBy(xpath = "//android.widget.ImageView[@content-desc='To Mobile']")
    private WebElement sendMoneyButton;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView[1]")
    private WebElement profileIcon;



    //=================================================Action Methods=========================================================

    public void clickAddOrWithdrawButton() {
        utils.click(addOrWithdrawButton);
    }
    public void clickBackBtnFromAddMoneyPage() {
        utils.click(BackBtnFromAddMoneyPage);
     }

    public void clickSendMoneyButton() {
        utils.click(sendMoneyButton);
    }

    public void clickProfileIcon() {
        utils.click(profileIcon);
    }

    // ---------------- Verification Methods ----------------
    public void verifyAddOrWithdrawButtonDisplayed() {
        assert utils.isDisplayed(addOrWithdrawButton) : "Add or Withdraw Money button is not displayed!";
    }

    public void verifySendMoneyButtonDisplayed() {
        assert utils.isDisplayed(sendMoneyButton) : "Send Money button is not displayed!";
    }

    public void verifyProfileIconDisplayed() {
        assert utils.isDisplayed(profileIcon) : "Profile Icon is not displayed!";
    }
}
