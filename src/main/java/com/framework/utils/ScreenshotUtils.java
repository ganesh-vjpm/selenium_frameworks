package com.framework.utils;

import com.framework.constants.FrameworkConstants;
import com.framework.driver.DriverManager;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * ScreenshotUtils — captures screenshots and saves them to the screenshots directory.
 */
public final class ScreenshotUtils {

    private static final Logger log = LogManager.getLogger(ScreenshotUtils.class);
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");

    private ScreenshotUtils() {}

    /**
     * Captures a screenshot for the given test name and returns the absolute file path.
     * Returns null if capture fails.
     */
    public static String captureScreenshot(String testName) {
        try {
            String timestamp = LocalDateTime.now().format(FORMATTER);
            String safeTestName = testName.replaceAll("[^a-zA-Z0-9_\\-]", "_");
            String fileName = safeTestName + "_" + timestamp + ".png";

            File screenshotDir = new File(FrameworkConstants.SCREENSHOT_PATH);
            screenshotDir.mkdirs();

            File destFile = new File(screenshotDir, fileName);
            File srcFile = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(srcFile, destFile);

            log.info("Screenshot saved: {}", destFile.getAbsolutePath());
            return destFile.getAbsolutePath();
        } catch (Exception e) {
            log.error("Failed to capture screenshot for '{}': {}", testName, e.getMessage());
            return null;
        }
    }

    /** Captures screenshot and returns as Base64 string (for embedding in report). */
    public static String captureScreenshotAsBase64() {
        try {
            return ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BASE64);
        } catch (Exception e) {
            log.error("Failed to capture screenshot as Base64: {}", e.getMessage());
            return null;
        }
    }
}
