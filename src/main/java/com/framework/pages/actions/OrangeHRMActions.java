package com.framework.pages.actions;

import com.framework.base.BasePage;
import com.framework.pages.locators.OrangeHRMLocators;
import com.framework.reports.ExtentManager;
import com.framework.utils.AssertUtils;
import com.framework.utils.WaitUtils;

/**
 * OrangeHRMActions — action methods for OrangeHRM.
 * Maps to TC_068: Login with IF Condition and WHILE Loop (Invalid + Valid Credentials).
 *
 * NOTE: The IF/WHILE control flow from the test case is implemented here as
 * regular Java conditions and loops — the business logic is preserved.
 */
public class OrangeHRMActions extends BasePage {

    // ─── Navigation ───────────────────────────────────────────────────────────

    public OrangeHRMActions navigateToOrangeHRM(String url) {
        navigateTo(url);
        ExtentManager.info("Navigated to OrangeHRM: " + url);
        return this;
    }

    // ─── Login Form ────────────────────────────────────────────────────────────

    public OrangeHRMActions enterUsername(String username) {
        type(OrangeHRMLocators.USERNAME_FIELD, username);
        ExtentManager.info("Entered username: " + username);
        return this;
    }

    public OrangeHRMActions enterPassword(String password) {
        type(OrangeHRMLocators.PASSWORD_FIELD, password);
        ExtentManager.info("Entered password: [hidden]");
        return this;
    }

    public OrangeHRMActions clickLoginButton() {
        click(OrangeHRMLocators.LOGIN_BUTTON);
        ExtentManager.info("Clicked Login button");
        return this;
    }

    // ─── Verification ─────────────────────────────────────────────────────────

    /**
     * Verify invalid credentials alert is visible (or in a given state).
     */
    public OrangeHRMActions verifyInvalidCredentialsAlert(String expectedState) {
        boolean isVisible = isDisplayed(OrangeHRMLocators.INVALID_CREDENTIALS_ALERT);
        if ("visible".equalsIgnoreCase(expectedState) || "Invalid credentials".equalsIgnoreCase(expectedState)) {
            AssertUtils.assertTrue(isVisible, "Invalid credentials alert should be visible");
            ExtentManager.pass("Invalid credentials alert is visible as expected");
        } else {
            AssertUtils.assertFalse(isVisible, "Invalid credentials alert should not be visible");
            ExtentManager.pass("Invalid credentials alert is not visible as expected");
        }
        return this;
    }

    /**
     * Returns true if the invalid credentials alert message is currently displayed.
     */
    public boolean isInvalidCredentialsAlertVisible() {
        return isDisplayed(OrangeHRMLocators.INVALID_CREDENTIALS_ALERT);
    }

    /**
     * TC_068 control flow: IF invalid credentials message is visible → print log.
     */
    public OrangeHRMActions handleInvalidLoginIf() {
        if (isInvalidCredentialsAlertVisible()) {
            log.info("IF BRANCH: Invalid login verified — alert message is displayed");
            ExtentManager.info("IF: Invalid credentials alert is visible — invalid login verified");
        }
        return this;
    }

    /**
     * TC_068 control flow: WHILE loop — retry login up to maxCount times until dashboard is visible.
     * @param validUsername valid username
     * @param validPassword valid password
     * @param maxCount      max retry count (from test data, default 5)
     */
    public OrangeHRMActions whileLoopLogin(String validUsername, String validPassword, int maxCount) {
        int loopCount = 0;
        while (loopCount < maxCount) {
            log.info("WHILE loop iteration: {}/{}", loopCount + 1, maxCount);
            ExtentManager.info("WHILE loop attempt " + (loopCount + 1) + " of " + maxCount);

            enterUsername(validUsername);
            enterPassword(validPassword);
            clickLoginButton();

            if (isDashboardVisible()) {
                log.info("WHILE: Dashboard visible — login successful after {} attempt(s)", loopCount + 1);
                ExtentManager.pass("Login successful on attempt " + (loopCount + 1));
                break;
            }
            loopCount++;
        }
        return this;
    }

    public boolean isDashboardVisible() {
        try {
            return WaitUtils.waitForElementVisible(OrangeHRMLocators.DASHBOARD_HEADING, 5) != null;
        } catch (Exception e) {
            return false;
        }
    }

    public OrangeHRMActions verifyDashboardHeading(String expectedState) {
        boolean isVisible = isDisplayed(OrangeHRMLocators.DASHBOARD_HEADING);
        if ("visible".equalsIgnoreCase(expectedState)) {
            AssertUtils.assertTrue(isVisible, "Dashboard heading should be visible");
            ExtentManager.pass("Dashboard heading is visible — logged in successfully");
        }
        return this;
    }

    // ─── Logout ────────────────────────────────────────────────────────────────

    public OrangeHRMActions clickUserProfileMenu() {
        click(OrangeHRMLocators.USER_PROFILE_MENU);
        ExtentManager.info("Clicked User Profile Menu");
        return this;
    }

    public OrangeHRMActions clickLogoutMenuItem() {
        click(OrangeHRMLocators.LOGOUT_MENU_ITEM);
        ExtentManager.info("Clicked Logout Menu Item");
        return this;
    }

    /**
     * Complete logout sequence: click profile → click logout.
     */
    public OrangeHRMActions logout() {
        clickUserProfileMenu();
        clickLogoutMenuItem();
        ExtentManager.info("Logged out from OrangeHRM");
        return this;
    }
}
