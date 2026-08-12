package com.spicepay.reports;

import com.spicepay.driver.MobileUtils;
import org.testng.ITestListener;
import org.testng.ITestResult;


public class ITestR implements ITestListener {
	
	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("Test Passed: " + result.getName());
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("Test Failed: " + result.getName());
        MobileUtils obj=new MobileUtils();
		
		String screenshotPath = obj.takeScreenShot("Test Failed");
        System.out.println("Screenshot stored at: " + screenshotPath);
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("Test Skipped: " + result.getName());
	}

}
