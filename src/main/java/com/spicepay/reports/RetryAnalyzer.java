package com.spicepay.reports;

 
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {
    private int maxRetryCount = 3;

    @Override
    public boolean retry(ITestResult result) {
         if (result.getStatus() == ITestResult.FAILURE) {
             if (maxRetryCount > 0) {
                maxRetryCount--;
                return true;  
            }
        }
        return false;  
    }
}
