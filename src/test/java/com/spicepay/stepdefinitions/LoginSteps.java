//package com.spicepay.stepdefinitions;
//
//import com.spicepay.driver.MobileUtils;
//import com.spicepay.pages.LoginPage;
//import io.cucumber.java.en.*;
//import org.apache.logging.log4j.LogManager;
//import org.apache.logging.log4j.Logger;
//import org.testng.Assert;
//
//public class LoginSteps {
//
//    private final TestContext context;
//    private final LoginPage login;
//    public static final Logger logger = LogManager.getLogger(MobileUtils.class);
//
//    public LoginSteps() {
//        this.context = TestContext.getInstance();
//        this.login = context.getLoginPage();  // ← FIXED
//    }
//
//    @When("user selects English Hello language")
//    public void selectLang() throws InterruptedException {
//        Thread.sleep(2000);
//        login.tapEnglishHello();
//    }
//
//    @When("user clicks Continue button")
//    public void clickContinue() throws InterruptedException {
//        Thread.sleep(2000);
//        login.tapContinue();
//    }
//
//    @When("user clicks Get Started button")
//    public void clickGetStarted() throws InterruptedException {
//        Thread.sleep(3000);
//        login.tapGetStarted();
//    }
//
//   @And("the user taps Allow All Access")
//   public void the_user_taps_allow_all_access() throws InterruptedException {
//       Thread.sleep(3000);
//       login.tapAllowAccess();
//   }
//
////    @And("the user taps Allow Permission button")
////    public void the_user_taps_allow_permission_button() throws InterruptedException {
////        Thread.sleep(3000);
////        login.tapPermission();
////    }
//
//    @When("user selects mobile number option")
//    public void selectMobileOption() throws InterruptedException {
//        Thread.sleep(3000);
//        login.tapMobileOption();
//    }
//    @When("the user enters MPIN {string}")
//    public void theUserEntersMPIN(String mpin) {
//         login.enterMpin();
//    }
//
//    @When("user clicks submit button")
//    public void submit() throws InterruptedException {
//        Thread.sleep(1000);
//        login.tapSubmit();
//        Thread.sleep(5000);
//    }
//
//    @When("the user taps on the Update App button")
//    public void tapUpdateAppButton() throws InterruptedException {
//        Thread.sleep(2000);
//        login.tapUpdateAppBtn();
//    }
//    @When("the user updates the app on the Play Store")
//    public void updateOnPlayStore() throws InterruptedException {
//        login.tapUpdateOnPlayStore();
//        Thread.sleep(16000);
//    }
//
//    @When("the user taps on the Open button")
//    public void tapOpenButton() throws InterruptedException {
//        Thread.sleep(10000);
//        login.tapOpenBtn();
//    }
//
//    @When("user selects SIM to link the mobile number")
//    public void user_selects_sim_to_link_the_mobile_number() throws InterruptedException {
//        Thread.sleep(5000);
//         login.tapSelectMobileNumber();
//    }
//
//    @When("the user taps on Select Link Your Mobile Number")
//    public void tapSelectLinkYourMobileNumber() throws InterruptedException {
//        Thread.sleep(5000);
//        login.tapSelectLinkYourMobileNumber();
//    }
//
//    @When("the user enters the MPIN again as {string}")
//    public void enterMpinAgain(String mpin) throws InterruptedException {
//        Thread.sleep(5000);
//        login.enterMpinAgain();
//    }
//
//    @When("the user taps the Submit button again")
//    public void tapSubmitAgain() throws InterruptedException {
//        Thread.sleep(4000);
//        login.tapSubmitAgain();
//        //Thread.sleep(6000);
//    }
//
//    @Then("home page should be displayed")
//    public void validateHome() {
//        Assert.assertTrue(login.isHomeDisplayed(), "Home page not displayed");
//    }
//
//
//
//
////    @When("user selects SIM to link the mobile number")
////    public void selectSim() throws InterruptedException {
////        Thread.sleep(3000);
////        login.tapSelectSim();
////    }
////
////    @When("user enters mobile number using keypad")
////    public void enterMobile() throws InterruptedException {
////        Thread.sleep(3000);
////        login.enterMobile();
////    }
//
////    @When("user allows all access permissions")
////    public void user_allows_all_access_permissions() {
////        // Write code here that turns the phrase above into concrete actions
////        throw new io.cucumber.java.PendingException();
////    }
//
//
////
////    @When("user enters mobile number using keypad")
////    public void user_enters_mobile_number_using_keypad() {
////        // Write code here that turns the phrase above into concrete actions
////        throw new io.cucumber.java.PendingException();
////    }
//
//}


package com.spicepay.stepdefinitions;

import com.spicepay.pages.LoginPage;
import io.cucumber.java.en.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

public class LoginSteps {


    private final TestContext context;
    private final LoginPage login;
    public static final Logger logger = LogManager.getLogger(LoginSteps.class);

    public LoginSteps() {
        this.context = TestContext.getInstance();
        this.login = context.getLoginPage();
    }

    @When("user selects English Hello language")
    public void selectLang() throws InterruptedException {
        logger.info("Step: Selecting English Hello language");
        Thread.sleep(2000);
        login.tapEnglishHello();
    }

    @When("user clicks Continue button")
    public void clickContinue() throws InterruptedException {
        logger.info("Step: Clicking Continue button");
        Thread.sleep(2000);
        login.tapContinue();
    }

    @When("user clicks Get Started button")
    public void clickGetStarted() throws InterruptedException {
        logger.info("Step: Clicking Get Started button");
        Thread.sleep(3000);
        login.tapGetStarted();
    }

    @And("the user taps Allow All Access")
    public void the_user_taps_allow_all_access() throws InterruptedException {
        logger.info("Step: Tapping Allow All Access");
        Thread.sleep(3000);
        login.tapAllowAccess();
    }

    @When("user selects mobile number option")
    public void selectMobileOption() throws InterruptedException {
        logger.info("Step: Selecting mobile number option");
        Thread.sleep(3000);
        login.tapMobileOption();
    }

    @When("the user enters MPIN {string}")
    public void theUserEntersMPIN(String mpin) {
        logger.info("Step: Entering MPIN");
        login.enterMpin();
    }

    @When("user clicks submit button")
    public void submit() throws InterruptedException {
        logger.info("Step: Clicking Submit button");
        Thread.sleep(1000);
        login.tapSubmit();
        Thread.sleep(5000);
    }

    @When("the user taps on the Update App button")
    public void tapUpdateAppButton() throws InterruptedException {
        logger.info("Step: Tapping Update App button");
        Thread.sleep(2000);
        login.tapUpdateAppBtn();
    }

    @When("the user updates the app on the Play Store")
    public void updateOnPlayStore() throws InterruptedException {
        logger.info("Step: Updating the app on Play Store");
        login.tapUpdateOnPlayStore();
        Thread.sleep(16000);
    }

    @When("the user taps on the Open button")
    public void tapOpenButton() throws InterruptedException {
        logger.info("Step: Tapping Open button");
        Thread.sleep(10000);
        login.tapOpenBtn();
    }

    @When("user selects SIM to link the mobile number")
    public void user_selects_sim_to_link_the_mobile_number() throws InterruptedException {
        logger.info("Step: Selecting SIM to link mobile number");
        Thread.sleep(5000);
        login.tapSelectMobileNumber();
    }

    @When("the user taps on Select Link Your Mobile Number")
    public void tapSelectLinkYourMobileNumber() throws InterruptedException {
        logger.info("Step: Tapping Select Link Your Mobile Number");
        Thread.sleep(5000);
        login.tapSelectLinkYourMobileNumber();
    }

    @When("the user enters the MPIN again as {string}")
    public void enterMpinAgain(String mpin) throws InterruptedException {
        logger.info("Step: Entering MPIN again");
        Thread.sleep(5000);
        login.enterMpinAgain();
    }

    @When("the user taps the Submit button again")
    public void tapSubmitAgain() throws InterruptedException {
        logger.info("Step: Tapping Submit button again");
        Thread.sleep(4000);
        login.tapSubmitAgain();
    }

    @Then("home page should be displayed")
    public void validateHome() {
        logger.info("Step: Validating home page is displayed");
        Assert.assertTrue(login.isHomeDisplayed(), "Home page not displayed");
    }


}
