package com.framework.base;

import com.framework.driver.DriverManager;
import com.framework.reports.ExtentManager;
import com.framework.utils.ScreenshotUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.lang.reflect.Method;

/**
 * BaseTest — parent of every test class.
 * Handles driver lifecycle, ExtentReport test creation,
 * screenshot on failure, and teardown.
 */
public abstract class BaseTest {

    protected final Logger log = LogManager.getLogger(getClass());

    @Parameters({"browser"})
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional("chrome") String browser, Method method) {
        log.info("========== START: {} | Browser: {} ==========", method.getName(), browser);
        DriverManager.initDriver(browser);
        ExtentManager.createTest(method.getName(), getTestDescription(method));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result, Method method) {
        if (result.getStatus() == ITestResult.FAILURE) {
            log.error("TEST FAILED: {}", method.getName());
            String screenshotPath = ScreenshotUtils.captureScreenshot(method.getName());
            ExtentManager.getTest().fail(result.getThrowable());
            if (screenshotPath != null) {
                ExtentManager.addScreenshot(screenshotPath, "Failure Screenshot");
            }
        } else if (result.getStatus() == ITestResult.SKIP) {
            log.warn("TEST SKIPPED: {}", method.getName());
            ExtentManager.getTest().skip(result.getThrowable());
        } else {
            log.info("TEST PASSED: {}", method.getName());
            ExtentManager.getTest().pass("Test passed successfully");
        }
        DriverManager.quitDriver();
        log.info("========== END: {} ==========", method.getName());
    }

    /**
     * Reads test description from @Test annotation if present, otherwise returns empty string.
     */
    private String getTestDescription(Method method) {
        org.testng.annotations.Test ann = method.getAnnotation(org.testng.annotations.Test.class);
        return (ann != null && !ann.description().isEmpty()) ? ann.description() : "";
    }
}
