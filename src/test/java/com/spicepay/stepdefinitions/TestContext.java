//package com.spicepay.stepdefinitions;
//
//import com.spicepay.driver.Mobil
package com.spicepay.stepdefinitions;

import com.spicepay.driver.MobileUtils;
import com.spicepay.pages.*;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.Scenario;

public class TestContext {

    private static TestContext instance;
    private Scenario scenario;
    private final MobileUtils mobileUtils;

    public LoginPage loginPage;
    public AddMoneyPage addMoneyPage;
    public BottomBarPage bottomBarPage;
    public DashboardPage dashboardPage;
    public NewDashboardRevamp newDashboardRevamp;
    public PassbookPage passbookPage;
    public SideBarPage sideBarPage;
    public WithdrawMoneyPage withdrawMoneyPage;
    public SendMoneyToBankPage sebSendMoneyPage;
    public SendMoneyToMobile sendMoneyToMobile;
    public SendMoneyToUPI_ID sendMoneyToUPIId;
    public IMPS_Page impsPage;
    public RaiseComplaintPage raiseComplaintPage;
    public BbpsFastagPage bbpsFastagPage;



    private TestContext() {
        this.mobileUtils = new MobileUtils();
    }

    public static synchronized TestContext getInstance() {
        if (instance == null) {
            instance = new TestContext();
        }
        return instance;
    }

    public void initializePages() {

        this.loginPage = new LoginPage(mobileUtils.getDriver(), mobileUtils);
        this.addMoneyPage = new AddMoneyPage(mobileUtils.getDriver(), mobileUtils);
        this.bottomBarPage = new BottomBarPage(mobileUtils.getDriver(), mobileUtils);
        this.dashboardPage = new DashboardPage(mobileUtils.getDriver(), mobileUtils);
        this.newDashboardRevamp = new NewDashboardRevamp(mobileUtils.getDriver(), mobileUtils);
        this.passbookPage = new PassbookPage(mobileUtils.getDriver(), mobileUtils);
        this.sideBarPage = new SideBarPage(mobileUtils.getDriver(), mobileUtils);
        this.withdrawMoneyPage = new WithdrawMoneyPage(mobileUtils.getDriver(), mobileUtils);
        this.sebSendMoneyPage = new SendMoneyToBankPage(mobileUtils.getDriver(), mobileUtils);
        this.sendMoneyToMobile = new SendMoneyToMobile(mobileUtils.getDriver(), mobileUtils);
        this.sendMoneyToUPIId = new SendMoneyToUPI_ID(mobileUtils.getDriver(), mobileUtils);
        this.impsPage = new IMPS_Page(mobileUtils.getDriver(), mobileUtils);
        this.raiseComplaintPage = new RaiseComplaintPage(mobileUtils.getDriver(), mobileUtils);
        this.bbpsFastagPage = new BbpsFastagPage(mobileUtils.getDriver(), mobileUtils);



    }

    public MobileUtils getMobileUtils() {
        return mobileUtils;
    }

    public Scenario getScenario() {
        return scenario;
    }

    public void setScenario(Scenario scenario) {
        this.scenario = scenario;
    }

    public AppiumDriver getDriver() {
        return mobileUtils.getDriver();
    }

    public LoginPage getLoginPage() {
        return loginPage;
    }

    public AddMoneyPage getAddMoneyPage() {
        return addMoneyPage;
    }

    public BottomBarPage getBottomBarPage() {
        return bottomBarPage;
    }

    public DashboardPage getDashboardPage() {
        return dashboardPage;
    }

    public NewDashboardRevamp getNewDashboardRevamp() {
        return newDashboardRevamp;
    }

    public PassbookPage getPassbookPage() {
        return passbookPage;
    }

    public SideBarPage getSideBarPage() {
        return sideBarPage;
    }

    public WithdrawMoneyPage getWithdrawMoneyPage() {
        return withdrawMoneyPage;
    }

    public SendMoneyToBankPage getSebSendMoneyPage() {
        return sebSendMoneyPage;
    }

    public SendMoneyToMobile getSendMoneyToMobile() {
        return sendMoneyToMobile;
    }

    public SendMoneyToUPI_ID getSendMoneyToUPIId() {
        return sendMoneyToUPIId;
    }

    public IMPS_Page getImpsPage() {
        return impsPage;
    }
    public RaiseComplaintPage getRaiseComplaintPage(){
        return raiseComplaintPage;
    }
    public BbpsFastagPage getBbpsFastagPage(){
        return bbpsFastagPage;
    }
}
