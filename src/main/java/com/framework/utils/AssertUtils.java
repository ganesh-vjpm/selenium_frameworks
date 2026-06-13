package com.framework.utils;

import com.framework.reports.ExtentManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

/**
 * AssertUtils — wraps TestNG assertions and logs results to ExtentReport.
 * Provides both hard and soft assertion variants.
 */
public final class AssertUtils {

    private static final Logger log = LogManager.getLogger(AssertUtils.class);
    private static final ThreadLocal<SoftAssert> softAssertThreadLocal = new ThreadLocal<>();

    private AssertUtils() {}

    // ─── Hard Assertions ──────────────────────────────────────────────────────

    public static void assertEquals(Object actual, Object expected, String message) {
        try {
            Assert.assertEquals(actual, expected, message);
            ExtentManager.pass("[ASSERT] " + message + " | Expected: " + expected + " | Actual: " + actual);
        } catch (AssertionError e) {
            ExtentManager.fail("[ASSERT FAIL] " + message + " | Expected: " + expected + " | Actual: " + actual);
            throw e;
        }
    }

    public static void assertTrue(boolean condition, String message) {
        try {
            Assert.assertTrue(condition, message);
            ExtentManager.pass("[ASSERT TRUE] " + message);
        } catch (AssertionError e) {
            ExtentManager.fail("[ASSERT FAIL] " + message + " | Condition was false");
            throw e;
        }
    }

    public static void assertFalse(boolean condition, String message) {
        try {
            Assert.assertFalse(condition, message);
            ExtentManager.pass("[ASSERT FALSE] " + message);
        } catch (AssertionError e) {
            ExtentManager.fail("[ASSERT FAIL] " + message + " | Condition was true");
            throw e;
        }
    }

    public static void assertContains(String actual, String expected, String message) {
        try {
            Assert.assertTrue(actual != null && actual.contains(expected),
                    message + " | Expected to contain: " + expected + " | Actual: " + actual);
            ExtentManager.pass("[ASSERT CONTAINS] " + message + " | Contains: '" + expected + "'");
        } catch (AssertionError e) {
            ExtentManager.fail("[ASSERT FAIL] " + message + " | '" + actual + "' does not contain '" + expected + "'");
            throw e;
        }
    }

    public static void assertNotNull(Object object, String message) {
        try {
            Assert.assertNotNull(object, message);
            ExtentManager.pass("[ASSERT NOT NULL] " + message);
        } catch (AssertionError e) {
            ExtentManager.fail("[ASSERT FAIL] " + message + " | Object was null");
            throw e;
        }
    }

    public static void assertNull(Object object, String message) {
        try {
            Assert.assertNull(object, message);
            ExtentManager.pass("[ASSERT NULL] " + message);
        } catch (AssertionError e) {
            ExtentManager.fail("[ASSERT FAIL] " + message + " | Object was not null: " + object);
            throw e;
        }
    }

    // ─── Soft Assertions ──────────────────────────────────────────────────────

    public static void initSoftAssert() {
        softAssertThreadLocal.set(new SoftAssert());
    }

    public static void softAssertEquals(Object actual, Object expected, String message) {
        SoftAssert sa = getSoftAssert();
        sa.assertEquals(actual, expected, message);
        log.info("[SOFT ASSERT EQUALS] {}", message);
    }

    public static void softAssertTrue(boolean condition, String message) {
        getSoftAssert().assertTrue(condition, message);
        log.info("[SOFT ASSERT TRUE] {}", message);
    }

    public static void softAssertContains(String actual, String expected, String message) {
        getSoftAssert().assertTrue(actual != null && actual.contains(expected),
                message + " | Expected to contain: " + expected);
    }

    public static void assertAllSoft() {
        try {
            getSoftAssert().assertAll();
            ExtentManager.pass("All soft assertions passed");
        } catch (AssertionError e) {
            ExtentManager.fail("Soft assertion failures: " + e.getMessage());
            throw e;
        } finally {
            softAssertThreadLocal.remove();
        }
    }

    private static SoftAssert getSoftAssert() {
        SoftAssert sa = softAssertThreadLocal.get();
        if (sa == null) {
            sa = new SoftAssert();
            softAssertThreadLocal.set(sa);
        }
        return sa;
    }
}
