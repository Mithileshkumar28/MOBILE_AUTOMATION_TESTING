package com.spicepay.tests;

import com.spicepay.driver.MobileUtils;
import com.spicepay.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class BaseTest {
    protected static MobileUtils util = new MobileUtils();
    private LoginPage login;

    @BeforeSuite(alwaysRun = true)
    public void beforeSuite() throws InterruptedException {
        // 1 Launch app and driver
        util.launch_Phone("Android", "15", "Vivo", "10BF3C1ZK7000R9", "C:\\Users\\chandan.gaun_spicemo\\Downloads\\SpicePay-v1.2.17(10031)-Dec26-05_42pm-production-release (1).apk");

        util.implicitWait1(60);
        util.takeScreenShot("App_Launched_Successfully");

        Thread.sleep(2000);

        // 2 Initialize LoginPage AFTER driver is ready
        login = new LoginPage(util.getDriver(), util);

        // 3 Perform login steps
        login.tapEnglishHello();
        Thread.sleep(2000);

        login.tapContinue();
        Thread.sleep(3000);

        login.tapGetStarted();
        Thread.sleep(3000);

        login.tapAllowAccess();
        login.tapMobileOption();

        login.enterMpin();
        Thread.sleep(1000);

        login.tapSubmit();
        Thread.sleep(5000);

        Thread.sleep(2000);
        login.tapUpdateAppBtn();

        login.tapUpdateOnPlayStore();
        Thread.sleep(16000);

        Thread.sleep(10000);
        login.tapOpenBtn();

        Thread.sleep(5000);
        login.tapSelectMobileNumber();

        Thread.sleep(5000);
        login.tapSelectLinkYourMobileNumber();

        Thread.sleep(5000);
        login.enterMpinAgain();

        Thread.sleep(4000);
        login.tapSubmitAgain();

        Assert.assertTrue(login.isHomeDisplayed(), "Home page not displayed");

    }

    @AfterSuite(alwaysRun = true)
    public void afterSuite() {

        util.quitDriver();
    }
}




//package com.spicepay.tests;
//
//import com.spicepay.driver.MobileUtils;
//import com.spicepay.pages.LoginPage;
//import com.spicepay.utils.EmailUtils;
//import org.testng.Assert;
//import org.testng.annotations.AfterSuite;
//import org.testng.annotations.BeforeSuite;
//
//public class BaseTest {
//
//    protected static MobileUtils util = new MobileUtils();
//    private LoginPage login;
//
//    @BeforeSuite(alwaysRun = true)
//    public void beforeSuite() throws InterruptedException {
//        util.launch_Phone(
//                "Android",
//                "15",
//                "Vivo",
//                "10BF3C1ZK7000R9",
//                "C:\\Users\\chandan.gaun_spicemo\\Downloads\\SpicePay-v1.2.17(10031)-Dec26-05_42pm-production-release.apk"
//        );
//
//        util.implicitWait1(60);
//        util.takeScreenShot("App_Launched_Successfully");
//
//        Thread.sleep(2000);
//
//        login = new LoginPage(util.getDriver(), util);
//
//        login.tapEnglishHello();
//        Thread.sleep(2000);
//
//        login.tapContinue();
//        Thread.sleep(3000);
//
//        login.tapGetStarted();
//        Thread.sleep(3000);
//
//        login.tapAllowAccess();
//        login.tapMobileOption();
//
//        login.enterMpin();
//        Thread.sleep(1000);
//
//        login.tapSubmit();
//        Thread.sleep(5000);
//
//        login.tapUpdateAppBtn();
//        login.tapUpdateOnPlayStore();
//        Thread.sleep(16000);
//
//        login.tapOpenBtn();
//        Thread.sleep(5000);
//
//        login.tapSelectMobileNumber();
//        Thread.sleep(5000);
//
//        login.tapSelectLinkYourMobileNumber();
//        Thread.sleep(5000);
//
//        login.enterMpinAgain();
//        Thread.sleep(4000);
//
//        login.tapSubmitAgain();
//        Assert.assertTrue(login.isHomeDisplayed(), "Home page not displayed");
//    }
//
//
//    @AfterSuite(alwaysRun = true)
//    public void afterSuite() {
//         util.quitDriver();
//    }
//
//
//
//}


