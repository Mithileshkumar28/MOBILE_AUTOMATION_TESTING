package com.spicepay.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.spicepay.driver.MobileUtils;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class BbpsFastagPage {

    private AppiumDriver driver;
    private MobileUtils utils;

    public BbpsFastagPage(AppiumDriver driver, MobileUtils utils) {
        this.driver = driver;
        this.utils = utils;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @FindBy(xpath = "//android.view.View[@content-desc='View all']")
    private WebElement VIEW_ALL;

    @FindBy(xpath = "//android.widget.ScrollView/android.view.View[2]")
    private WebElement IMAGE_VIEW;

    @FindBy(xpath = "//android.widget.ImageView[@content-desc='Fastag']")
    private WebElement FASTTAG_IMAGE;

    @FindBy(xpath = "//android.view.View[@content-desc='Axis Bank Fastag']")
    private WebElement AXIS_BANK_FASTTAG;

    @FindBy(xpath = "//android.widget.ImageView[@content-desc='Home Axis Bank Fastag Pay Bill']")
    private WebElement AXIS_BANK_HOMEPAYBILL;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.view.View[2]/android.view.View/android.widget.EditText")
    private WebElement VECHILENO_FIELD;

    @FindBy(xpath = "//android.view.View[@content-desc='Home']")
    private WebElement HOME_NICKNAME;

    @FindBy(xpath = "//android.widget.Button[@content-desc='Get Bill']")
    private WebElement GETBILL_BUTTON;

    @FindBy(xpath = "//android.widget.Button[@content-desc='Link Account']")
    private WebElement LINK_ACCOUNT_BUTTON;

    @FindBy(xpath = "//android.widget.Button[@content-desc='Pay ₹1.0']")
    private WebElement PAY_BUTTON;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View")
    private WebElement NAV_BAR_BACKGROUND;

    @FindBy(xpath = "//android.view.View[@content-desc='SUBMIT']")
    private WebElement SubmitBtn;

    @FindBy(xpath = "//android.view.View[@content-desc='Payment Successful']")
    private WebElement SUCCESS_MESSAGE ;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.ImageView[1]")
    private WebElement BACK_BUTTON;


    //================================================Methods Calling=========================================================


    public void clickOnViewAll(){
        utils.click(VIEW_ALL,"View all");
    }

    public void searchBiller(){
        utils.sendKeys(IMAGE_VIEW,"fastag");
    }

    public void clickOnFastagImage(){
        utils.click(FASTTAG_IMAGE);
    }

    public void searchAxisBiller(){
        utils.sendKeys(IMAGE_VIEW,"Axis Bank Fastag");
    }
    public void axisBankFastag(){
        utils.click(AXIS_BANK_FASTTAG);
    }

    public void homePageBillerAxisBank(){
        utils.click(AXIS_BANK_HOMEPAYBILL);
    }

    public void vechileField(){
        utils.sendKeys(VECHILENO_FIELD,"PB65BH4272");
    }
    public void homeName(){
        utils.click(HOME_NICKNAME);
    }

    public void clickOnBiller(){
        utils.click(GETBILL_BUTTON);
    }

    public void clickOnLinkAccount(){
        utils.click(LINK_ACCOUNT_BUTTON);
    }

    public void clickOnPayButton(){
        utils.click(PAY_BUTTON);
    }

    public void navBarGround(){
        utils.click(NAV_BAR_BACKGROUND);
    }

    public void clickOnSubmitBtn(){
        utils.click(SubmitBtn);
    }

    public void verifySuccessesMessage(){
        Assert.assertTrue(SUCCESS_MESSAGE.isDisplayed(),"Money Transfer Is Not Successful");
    }

    public void clickOnBACK_BUTTON(){
        utils.click(BACK_BUTTON);
    }


}


