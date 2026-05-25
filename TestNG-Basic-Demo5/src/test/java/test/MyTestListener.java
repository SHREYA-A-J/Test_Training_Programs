package test;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;
 
public class MyTestListener implements ITestListener {
 
    @Override
    public void onStart(ITestContext context) {
        Reporter.log("=== SUITE STARTED: " + context.getName() + " ===", true);
    }
 
    @Override
    public void onTestStart(ITestResult result) {
        Reporter.log("[START] " + result.getMethod().getMethodName(), true);
    }
 
    @Override
    public void onTestSuccess(ITestResult result) {
        Reporter.log("[PASS] " + result.getMethod().getMethodName(), true);
    }
 
    @Override
    public void onTestFailure(ITestResult result) {
        Reporter.log("[FAIL] " + result.getMethod().getMethodName(), true);
        Reporter.log("Reason: " + result.getThrowable(), true);
    }
 
    @Override
    public void onTestSkipped(ITestResult result) {
        Reporter.log("[SKIP] " + result.getMethod().getMethodName(), true);
    }
 
    @Override
    public void onFinish(ITestContext context) {
        Reporter.log("=== SUITE FINISHED: " + context.getName() + " ===", true);
    }
}