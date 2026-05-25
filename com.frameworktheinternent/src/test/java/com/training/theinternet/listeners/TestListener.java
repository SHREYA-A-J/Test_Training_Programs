package com.training.theinternet.listeners;

import java.lang.reflect.Method;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.training.theinternet.base.BaseTest;
import com.training.theinternet.utils.ExtentManager;

public class TestListener implements ITestListener {
    private static final Logger logger = LogManager.getLogger(TestListener.class);

    private static final ExtentReports extentReports = ExtentManager.getInstance();
    private static final ThreadLocal<ExtentTest> testLogger = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        logger.info("===== Test Suite Started: {} =====", context.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        logger.info("Starting test: {}", testName);
        ExtentTest extentTest = extentReports.createTest(testName);
        testLogger.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        logger.info("Test passed: {}", result.getMethod().getMethodName());
        testLogger.get().pass("Test passed successfully");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        logger.error("Test failed: {}", testName, result.getThrowable());
        testLogger.get().fail(result.getThrowable());

        Object currentClass = result.getInstance();
        if (currentClass instanceof BaseTest) {
            String screenshotPath = ((BaseTest) currentClass).captureScreenshot(testName);
            if (screenshotPath != null) {
                try {
                    testLogger.get().fail("Screenshot captured",
                            MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
                } catch (Exception exception) {
                    logger.error("Unable to attach screenshot to extent report", exception);
                }
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        logger.warn("Test skipped: {}", result.getMethod().getMethodName());
        testLogger.get().skip("Test skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        logger.info("===== Test Suite Finished: {} =====", context.getName());
        extentReports.flush();
    }
}