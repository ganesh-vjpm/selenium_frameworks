package com.framework.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.framework.constants.FrameworkConstants;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;

/**
 * ExtentManager — Singleton that manages the ExtentReports instance and
 * per-thread ExtentTest instances (supports parallel execution).
 *
 * Lifecycle:
 *   ExtentManager.initReports()  — called once by TestNG Suite listener
 *   ExtentManager.createTest()   — called per test method
 *   ExtentManager.flushReports() — called once at suite end
 */
public final class ExtentManager {

    private static final Logger log = LogManager.getLogger(ExtentManager.class);
    private static ExtentReports extentReports;
    private static final ThreadLocal<ExtentTest> testThreadLocal = new ThreadLocal<>();

    private ExtentManager() {}

    public static synchronized void initReports() {
        if (extentReports == null) {
            String reportDir = FrameworkConstants.REPORT_PATH;
            new File(reportDir).mkdirs();
            String reportPath = FrameworkConstants.EXTENT_REPORT_PATH;

            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
            sparkReporter.config().setTheme(Theme.DARK);
            sparkReporter.config().setDocumentTitle(FrameworkConstants.REPORT_TITLE);
            sparkReporter.config().setReportName(FrameworkConstants.REPORT_NAME);
            sparkReporter.config().setEncoding("UTF-8");
            sparkReporter.config().setTimeStampFormat("yyyy-MM-dd HH:mm:ss");

            extentReports = new ExtentReports();
            extentReports.attachReporter(sparkReporter);
            extentReports.setSystemInfo("OS", System.getProperty("os.name"));
            extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));
            extentReports.setSystemInfo("Framework", "Selenium + TestNG + ExtentReports");
            extentReports.setSystemInfo("Author", "QA Team");

            log.info("ExtentReports initialised: {}", reportPath);
        }
    }

    public static void createTest(String testName, String description) {
        if (extentReports == null) {
            initReports();
        }
        ExtentTest test = (description != null && !description.isEmpty())
                ? extentReports.createTest(testName, description)
                : extentReports.createTest(testName);
        testThreadLocal.set(test);
    }

    public static ExtentTest getTest() {
        ExtentTest test = testThreadLocal.get();
        if (test == null) {
            throw new IllegalStateException("ExtentTest not initialised for thread: "
                    + Thread.currentThread().getName());
        }
        return test;
    }

    public static void log(Status status, String message) {
        getTest().log(status, message);
    }

    public static void pass(String message) {
        getTest().pass(message);
        log.info("[PASS] {}", message);
    }

    public static void fail(String message) {
        getTest().fail(message);
        log.error("[FAIL] {}", message);
    }

    public static void skip(String message) {
        getTest().skip(message);
        log.warn("[SKIP] {}", message);
    }

    public static void info(String message) {
        getTest().info(message);
        log.info("[INFO] {}", message);
    }

    public static void warning(String message) {
        getTest().warning(message);
        log.warn("[WARN] {}", message);
    }

    public static void addScreenshot(String screenshotPath, String title) {
        try {
            getTest().info(title, MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
        } catch (Exception e) {
            log.error("Failed to add screenshot to report: {}", e.getMessage());
        }
    }

    public static void assignCategory(String... categories) {
        for (String category : categories) {
            getTest().assignCategory(category);
        }
    }

    public static void assignAuthor(String... authors) {
        for (String author : authors) {
            getTest().assignAuthor(author);
        }
    }

    public static synchronized void flushReports() {
        if (extentReports != null) {
            extentReports.flush();
            log.info("ExtentReports flushed successfully");
        }
    }

    public static void removeTest() {
        testThreadLocal.remove();
    }
}
