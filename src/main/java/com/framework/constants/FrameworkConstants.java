package com.framework.constants;

/**
 * Central constants registry for the entire framework.
 * All magic strings, timeouts, file paths, and sheet names live here.
 */
public final class FrameworkConstants {

    private FrameworkConstants() {
        throw new UnsupportedOperationException("Constants class cannot be instantiated");
    }

    // ─── Timeouts ─────────────────────────────────────────────────────────────
    public static final int IMPLICIT_WAIT_SEC        = 10;
    public static final int EXPLICIT_WAIT_SEC        = 20;
    public static final int PAGE_LOAD_TIMEOUT_SEC    = 60;
    public static final int FLUENT_WAIT_POLLING_MS   = 500;

    // ─── Browser ──────────────────────────────────────────────────────────────
    public static final String CHROME  = "chrome";
    public static final String FIREFOX = "firefox";
    public static final String EDGE    = "edge";
    public static final String SAFARI  = "safari";

    // ─── Test Data File ───────────────────────────────────────────────────────
    public static final String TESTDATA_FILE_PATH  = "testdata/walnut-test-cases-selected-2026-06-12.xlsx";
    public static final String SHEET_TESTCASES     = "Test Cases Export";
    public static final String SHEET_TESTDATA      = "Test Data";
    public static final String SHEET_OBJECTS       = "Objects";

    // ─── Report ───────────────────────────────────────────────────────────────
    public static final String REPORT_PATH         = "reports/";
    public static final String REPORT_TITLE        = "Selenium Automation Test Report";
    public static final String REPORT_NAME         = "Test Execution Report";
    public static final String EXTENT_REPORT_PATH  = "reports/ExtentReport.html";

    // ─── Screenshots ──────────────────────────────────────────────────────────
    public static final String SCREENSHOT_PATH     = "screenshots/";

    // ─── Config Keys ──────────────────────────────────────────────────────────
    public static final String CONFIG_BROWSER      = "browser";
    public static final String CONFIG_HEADLESS     = "headless";
    public static final String CONFIG_IMPLICIT     = "implicit.wait";
    public static final String CONFIG_EXPLICIT     = "explicit.wait";

    // ─── Application URLs ─────────────────────────────────────────────────────
    public static final String DEMOQA_URL              = "https://demoqa.com";
    public static final String GLOBALSQA_URL           = "https://www.globalsqa.com/angularJs-protractor/BankingProject/#/login";
    public static final String ORANGEHRM_URL           = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
    public static final String AUTOMATIONEXERCISE_URL  = "https://automationexercise.com";
    public static final String BLAZEDEMO_URL           = "http://blazedemo.com";

    // ─── Test Case IDs ────────────────────────────────────────────────────────
    public static final String TC_067 = "TC_067";
    public static final String TC_065 = "TC_065";
    public static final String TC_068 = "TC_068";
    public static final String TC_066 = "TC_066";
    public static final String TC_002 = "TC_002";

    // ─── Step Types ───────────────────────────────────────────────────────────
    public static final String STEP_TYPE_WEB          = "web";
    public static final String STEP_TYPE_API          = "api";
    public static final String STEP_TYPE_CONTROL_FLOW = "control_flow";
    public static final String STEP_TYPE_FUNCTION     = "function";

    // ─── Control Flow Actions ─────────────────────────────────────────────────
    public static final String CF_IF_START    = "if_start";
    public static final String CF_IF_END      = "if_end";
    public static final String CF_ELSE        = "else";
    public static final String CF_WHILE_START = "while_start";
    public static final String CF_WHILE_END   = "while_end";

    // ─── Retry ────────────────────────────────────────────────────────────────
    public static final int RETRY_COUNT = 1;

    // ─── Misc ─────────────────────────────────────────────────────────────────
    public static final String PASS    = "PASS";
    public static final String FAIL    = "FAIL";
    public static final String SKIP    = "SKIP";
    public static final String EMPTY   = "";
    public static final String NA      = "N/A";
}
