package com.framework.listeners;

import com.framework.reports.ExtentManager;
import com.framework.utils.ScreenshotUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.*;

/**
 * TestListener — TestNG ITestListener that integrates with ExtentManager.
 * Register in testng.xml or via @Listeners annotation.
 *
 * Handles: test start, pass, fail, skip, finish.
 */
public class TestListener implements ITestListener {

    private static final Logger log = LogManager.getLogger(TestListener.class);

    @Override
    public void onStart(ITestContext context) {
        log.info("===== TEST SUITE STARTED: {} =====", context.getName());
        ExtentManager.initReports();
    }

    @Override
    public void onFinish(ITestContext context) {
        log.info("===== TEST SUITE FINISHED: {} =====", context.getName());
        log.info("Passed: {} | Failed: {} | Skipped: {}",
                context.getPassedTests().size(),
                context.getFailedTests().size(),
                context.getSkippedTests().size());
        ExtentManager.flushReports();
    }

    @Override
    public void onTestStart(ITestResult result) {
        log.info("----- Test Started: {} -----", result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        log.info("[PASS] {}", result.getName());
        ExtentManager.pass("Test passed: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        log.error("[FAIL] {} | Error: {}", result.getName(),
                result.getThrowable() != null ? result.getThrowable().getMessage() : "Unknown error");

        String screenshotPath = ScreenshotUtils.captureScreenshot(result.getName());
        if (screenshotPath != null) {
            ExtentManager.addScreenshot(screenshotPath, "Failure Screenshot");
        }
        ExtentManager.fail("Test failed: " + result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        log.warn("[SKIP] {} | Reason: {}", result.getName(),
                result.getThrowable() != null ? result.getThrowable().getMessage() : "No reason");
        ExtentManager.skip("Test skipped: "
                + (result.getThrowable() != null ? result.getThrowable().getMessage() : "No reason"));
    }

    @Override
    public void onTestFailedWithTimeout(ITestResult result) {
        log.error("[TIMEOUT] {}", result.getName());
        ExtentManager.fail("Test timed out: " + result.getName());
    }
}
