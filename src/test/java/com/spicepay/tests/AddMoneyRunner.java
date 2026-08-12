package com.spicepay.tests;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features/addMoney.feature",
        glue = "com.spicepay.stepdefinitions",
        plugin = {"pretty", "html:target/addMoney-report.html" ,
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:" },
        monochrome = true
)
public class AddMoneyRunner extends AbstractTestNGCucumberTests {
}

