package com.training.theinternet.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public final class ExtentManager {
    private static ExtentReports extentReports;

    private ExtentManager() { }

    public static synchronized ExtentReports getInstance() {
        if (extentReports == null) {
            ExtentSparkReporter sparkReporter =
                new ExtentSparkReporter("test-output/ExtentReport.html");
            sparkReporter.config().setReportName("The-Internet Automation Report");
            sparkReporter.config().setDocumentTitle("Extent Report - The Internet App");

            extentReports = new ExtentReports();
            extentReports.attachReporter(sparkReporter);
            extentReports.setSystemInfo("Framework", "Maven + Selenium + TestNG + POM + POI");
            extentReports.setSystemInfo("Application", "The Internet App");
            extentReports.setSystemInfo("Author", "Automation Framework");
        }
        return extentReports;
    }
}