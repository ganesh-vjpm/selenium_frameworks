package com.framework.pages.actions;

import com.framework.base.BasePage;
import com.framework.pages.locators.GlobalSQALocators;
import com.framework.reports.ExtentManager;
import com.framework.utils.AssertUtils;

/**
 * GlobalSQAActions — action methods for GlobalSQA Banking Project.
 * Maps to TC_065: Customer Login with Hermoine Granger and Logout.
 */
public class GlobalSQAActions extends BasePage {

    // ─── Navigation ───────────────────────────────────────────────────────────

    public GlobalSQAActions navigateToGlobalSQA(String url) {
        navigateTo(url);
        ExtentManager.info("Navigated to: " + url);
        return this;
    }

    // ─── Login Flow ────────────────────────────────────────────────────────────

    /**
     * Click Customer Login button on home page.
     */
    public GlobalSQAActions clickCustomerLogin() {
        click(GlobalSQALocators.CUSTOMER_LOGIN_BUTTON);
        ExtentManager.info("Clicked Customer Login button");
        return this;
    }

    /**
     * Select customer name from the dropdown.
     * @param customerName e.g. "Hermoine Granger"
     */
    public GlobalSQAActions selectCustomerName(String customerName) {
        selectByVisibleText(GlobalSQALocators.YOUR_NAME_DROPDOWN, customerName);
        ExtentManager.info("Selected customer: " + customerName);
        return this;
    }

    /**
     * Click the Login button (after selecting name).
     */
    public GlobalSQAActions clickLogin() {
        click(GlobalSQALocators.LOGIN_BUTTON);
        ExtentManager.info("Clicked Login button");
        return this;
    }

    // ─── Verification ─────────────────────────────────────────────────────────

    /**
     * Verify welcome message contains expected text.
     * @param welcomeMessage e.g. "Welcome Hermoine Granger !!"
     */
    public GlobalSQAActions verifyWelcomeMessageContains(String welcomeMessage) {
        String actual = getText(GlobalSQALocators.WELCOME_MESSAGE);
        AssertUtils.assertContains(actual, welcomeMessage,
                "Welcome message should contain: " + welcomeMessage);
        ExtentManager.pass("Welcome message verified: " + actual);
        return this;
    }

    // ─── Logout ────────────────────────────────────────────────────────────────

    /**
     * Click Logout button.
     */
    public GlobalSQAActions clickLogout() {
        click(GlobalSQALocators.LOGOUT_BUTTON);
        ExtentManager.info("Clicked Logout button");
        return this;
    }
}
