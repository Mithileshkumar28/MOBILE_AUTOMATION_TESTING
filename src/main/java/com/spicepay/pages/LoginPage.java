package com.spicepay.pages;

import com.spicepay.driver.MobileUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.spicepay.driver.MobileUtils.driver;

public class LoginPage {

    public LoginPage(AppiumDriver driver, MobileUtils mobileUtils) {
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='English\nHello']")
    private WebElement englishHello;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc='Continue']")
    private WebElement continueButton;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Get Started']")
    private WebElement getStartedButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc='Allow all access']")
    private WebElement allowAllAccess;

    @AndroidFindBy(id = "com.android.permissioncontroller:id/permission_allow_button")
    private WebElement allowPermissionBtn;

    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@content-desc,'airtel')]")
    private WebElement mobileNumOption;

    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@content-desc,'Sim')]")
    private WebElement selectSimButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc='2']")
    private WebElement numTwo;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc='6']")
    private WebElement numSix;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc='0']")
    private WebElement numZero;

    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']//android.widget.Button[12]")
    private WebElement submitButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc='Update App']")
    private WebElement UpdateAppBtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Update']")
    private WebElement updateOnPlayStore;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Open']")
    private WebElement openBtn;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='airtel:+919219329218']")
    private WebElement selectMobileNumber;

    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@content-desc,'Sim 1') and contains(@content-desc,'airtel')]")
    private WebElement selectLinkYourMobileNumber;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='2']")
    private WebElement numTwo2;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='6']")
    private WebElement numSix6;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='0']")
    private WebElement  numZero0;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='SUBMIT']")
    private WebElement Submit_Button;

    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView[2]")
    private WebElement homeScreen;

    // ---------- ACTION METHODS ----------

    public void tapEnglishHello() {
        englishHello.click();
    }
    public void tapContinue() {
        continueButton.click();
    }
    public void tapGetStarted() {
        getStartedButton.click();
    }
    public void tapAllowAccess() {
        allowAllAccess.click();
    }
    public void tapPermission() {
        allowPermissionBtn.click();
    }
    public void tapMobileOption() {
        mobileNumOption.click();
    }

    public void enterMpin() {
        numTwo.click();
        numSix.click();
        numZero.click();
        numZero.click();
    }
    public void tapSubmit() {
        submitButton.click();
    }
    public void tapUpdateAppBtn(){
        UpdateAppBtn.click();
    }
    public void tapUpdateOnPlayStore(){
        updateOnPlayStore.click();
    }


    public void tapOpenBtn() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//androidx.compose.ui.platform.ComposeView[@resource-id='com.android.vending:id/0_resource_name_obfuscated']/android.view.View/android.view.View[1]/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View[3]")));
        element.click();
    }


    public void tapSelectMobileNumber() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(selectMobileNumber));
        selectMobileNumber.click();
    }

    public void tapSelectLinkYourMobileNumber(){
        selectLinkYourMobileNumber.click();
    }

    public void enterMpinAgain() {
        numTwo2.click();
        numSix6.click();
        numZero0.click();
        numZero0.click();
    }
    public void tapSubmitAgain() {
        Submit_Button.click();
    }

    public boolean isHomeDisplayed() {
        return homeScreen.isDisplayed();
    }
}
