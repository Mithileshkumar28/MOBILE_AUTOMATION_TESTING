package com.spicepay.pages;

import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.spicepay.driver.MobileUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

import java.time.Duration;
import java.util.Collections;

public class NewDashboardRevamp {

    private AppiumDriver driver;
    private MobileUtils utils;

    public NewDashboardRevamp(AppiumDriver driver, MobileUtils utils) {
        this.driver = driver;
        this.utils = utils;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    // ----------------- Locators -----------------
    @FindBy(xpath = "//android.view.View[contains(@content-desc, 'ACCOUNT BALANCE')]/android.widget.ImageView")
    public WebElement newHideShowBalance;

    @FindBy(xpath = "//android.widget.Button[@content-desc='Add or Withdraw Money']")
    public WebElement addOrWithdrawButton;

    @FindBy(xpath = "//android.view.View[contains(@content-desc, 'View all')]")
    public WebElement viewAll;

    @FindBy(xpath = "//android.widget.ImageView[@content-desc='To Mobile']")
    public WebElement toMobileButton;

    @FindBy(xpath = "//android.widget.ImageView[@content-desc='Back']")
    private WebElement backButtonAddMoney;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.ImageView[1]")
    private WebElement backButtonViewAll;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView")
    private WebElement backButtonSendMoneySection;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView[3]")
    private WebElement languageChangeButton;

    @FindBy(xpath = "//android.view.View[contains(@content-desc, '9219329218@spicepay')]")
    private WebElement hindiUpiId;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View/android.widget.ImageView")
    private WebElement helpButton;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView[4]")
    private WebElement alertButton;

    @FindBy(xpath = "//android.view.View[@content-desc='भाषा बदलें']")
    private WebElement changeLanguage;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView")
    private WebElement backFromChangeLanguage;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView[1]")
    private WebElement profileIcon;

    @FindBy(xpath = "//android.view.View[@content-desc='भाषा बदलें']")
    private WebElement changeLanguageButton;

    @FindBy(xpath = "//android.view.View[@content-desc=\"English\nHello\"]")
    private WebElement englishHelloOption;

    @FindBy(xpath = "//android.widget.Button[@content-desc='Update']")
    private WebElement applyButton;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView[1]")
    private WebElement profileIco2;

    @FindBy(xpath = "//android.view.View[@content-desc='Need Help']")
    private WebElement needHelpButton;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView[1]")
    private WebElement profileIcon3;

    @FindBy(xpath = "//android.widget.Switch[@content-desc=\"Voice Alert\nTurned OFF\"]")
    private WebElement voiceAlertSwitch;


    // ----------------- Actions -----------------
    public void clickHideShowBalance() {
        utils.click(newHideShowBalance);
    }

    public void clickAddOrWithdrawButton() {
        utils.click(addOrWithdrawButton);
    }

    public void clickViewAll() {
        utils.click(viewAll);
    }

    public void clickToMobileButton() {
        utils.click(toMobileButton);
    }

    public void clickBackFromAddMoney() throws InterruptedException {
        utils.click(backButtonAddMoney);
     }

    public void  swipeUp10PercentPage(){
        utils.swipeUp8Percent();
    }

    public void clickBackFromViewAll() throws InterruptedException {
        utils.click(backButtonViewAll);
    }

    public void clickBackFromSendMoney() {
        utils.click(backButtonSendMoneySection);
    }

    public void clickLanguageChangeButton() {
        utils.click(languageChangeButton);
    }

    public void clickHindiUpiId() {
        utils.click(hindiUpiId);
    }

    public void clickHelpButton() {
        utils.click(helpButton); }

    public void clickAlertButton() {
        utils.click(alertButton);
    }

    public void clickChangeLanguage() {
        utils.click(changeLanguage);
    }

    public void clickBackFromChangeLanguage() {
        utils.click(backFromChangeLanguage);
    }
    public void clickProfileIcon() {
        profileIcon.click();
    }
    public void clickChangeLanguageButton() {
        changeLanguageButton.click();

    }
    public void clickEnglishHelloOption() throws InterruptedException {
        englishHelloOption.click();
        Thread.sleep(2000);

    }
    public void clickApplyButton() {
        applyButton.click();

    }
    public void clickProfileIco2() throws InterruptedException {
            profileIco2.click();
            Thread.sleep(2000);
            utils.swipeUp8Percent();

    }
    public void clickNeedHelpButton() throws InterruptedException {
        needHelpButton.click();
        Thread.sleep(1000);
        driver.navigate().back();

    }

}