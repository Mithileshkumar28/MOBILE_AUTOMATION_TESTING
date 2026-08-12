package com.spicepay.tests;

import com.aventstack.extentreports.service.ExtentService;
import com.spicepay.driver.MobileUtils;
import com.spicepay.stepdefinitions.Hooks;
import com.spicepay.utils.EmailUtils;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

@CucumberOptions(

        features = {
//                "src/test/resources/features/SideBar.feature",             // Priority 7
//                "src/test/resources/features/addMoney.feature",            // Priority 2
//                "src/test/resources/features/bottomBar.feature",           // Priority 3
//                "src/test/resources/features/DashBoard.feature",           // Priority 4
//                "src/test/resources/features/NewDashboardRevamp.feature",  // Priority 5
//                "src/test/resources/features/Passbook.feature",            // Priority 6
//                "src/test/resources/features/SendMoney.feature",           // Priority 8
//                "src/test/resources/features/SendMoneyToMobile.feature",   // Priority 9
//                "src/test/resources/features/SendMoneyToUPI_ID.feature",   // Priority 10
//                "src/test/resources/features/IMPS.feature",                // Priority 11
//                "src/test/resources/features/WithdrawMoney.feature",       // Priority 12
                "src/test/resources/features/RaiseComplaint.feature"       // Priority 13

        },

        glue = "com.spicepay.stepdefinitions",
        plugin = {"pretty", "html:target/cucumber-report.html" ,
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:" },
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {

    private static MobileUtils util = new MobileUtils();

    @BeforeSuite(alwaysRun = true)
    public void beforeSuite() {
        util.launch_Phone("Android", "15", "Vivo", "10BF3C1ZK7000R9", "C:\\Users\\chandan.gaun_spicemo\\Downloads\\SpicePay-v1.2.17(10031)-Dec26-05_42pm-production-release.apk");
        util.implicitWait1(60);
        util.takeScreenShot("App_Launched_Successfully");
        ExtentService.getInstance().setSystemInfo("Tester","Chandan");
     }


    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        util.quitDriver();
        String reportPathHTML = "target/reports/SparkReport.html";
        String reportPathPDF = "target/reports/ExtentPdf.pdf";
        System.out.println(Hooks.pass +"  "+Hooks.fail+"  "+ Hooks.total);
        int passpercent=(Hooks.pass*100)/Hooks.total ;
        int failPercent=(Hooks.fail*100)/Hooks.total ;

        sendEmailWithReport(reportPathHTML,reportPathPDF,passpercent,failPercent);
    }

    private void sendEmailWithReport(String reportPathHTML, String ReportPDF,int percentagePass, int percentageFail) {
        String subject = "Test Execution Report";
        String body = "Test suite has completed. Please find the attached results.";
        EmailUtils.sendEmailWithAttachments(subject, body, reportPathHTML, ReportPDF,null,percentagePass,percentageFail);
        System.out.println("Email has been triggered successfully");
    }


}
