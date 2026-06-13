package com.framework.tests;

import com.framework.base.BaseTest;
import com.framework.listeners.RetryAnalyzer;
import com.framework.listeners.TestListener;
import com.framework.pages.actions.OrangeHRMActions;
import com.framework.reports.ExtentManager;
import com.framework.testdata.TestDataProvider;
import com.framework.testdata.TestDataProvider.OrangeHRMTestData;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

/**
 * TC_068 — OrangeHRM Login with IF Condition and WHILE Loop
 * Tests invalid credentials followed by valid login via control-flow logic.
 *
 * Steps:
 *   1.  Navigate to OrangeHRM login
 *   2-3. Enter invalid credentials
 *   4.  Click Login
 *   5.  Verify invalid credentials alert visible
 *   6.  IF: invalid alert visible → log message
 *   7.  Print: Invalid login verified
 *   8.  WHILE: loop_count < max_count (max 5) → enter valid credentials & login
 *   9-11. Enter valid username/password → click login
 *   12. Verify Dashboard is visible
 *   13. Click User Profile
 *   14. Click Logout
 *   15. End While
 *   16. Else: print invalid message not displayed
 *   17. End If
 */
@Listeners(TestListener.class)
public class TC068_OrangeHRMTest extends BaseTest {

    @Test(
        description = "TC_068: OrangeHRM Login with IF Condition and WHILE Loop (Invalid + Valid Credentials)",
        retryAnalyzer = RetryAnalyzer.class
    )
    public void tc068_OrangeHRMLoginWithControlFlow() {
        ExtentManager.assignCategory("OrangeHRM", "Regression", "Login");
        ExtentManager.assignAuthor("Ganesh");

        OrangeHRMTestData data = TestDataProvider.getOrangeHRMTestData();
        OrangeHRMActions page = new OrangeHRMActions();

        // Step 1: Navigate
        page.navigateToOrangeHRM(data.url);

        // Steps 2-3: Enter invalid credentials
        page.enterUsername(data.invalidUsername);
        page.enterPassword(data.invalidPassword);

        // Step 4: Click Login
        page.clickLoginButton();

        // Step 5: Verify invalid credentials alert
        page.verifyInvalidCredentialsAlert(data.expectedState);

        // Steps 6-18: IF/WHILE control flow translated to Java
        if (page.isInvalidCredentialsAlertVisible()) {
            ExtentManager.info("IF BRANCH: Invalid login verified");

            // WHILE loop: retry login with valid credentials
            page.whileLoopLogin(data.validUsername, data.validPassword, data.maxCount);

            // Step 12: Verify Dashboard heading
            page.verifyDashboardHeading(data.expectedState2);

            // Steps 13-14: Logout
            page.logout();

        } else {
            ExtentManager.info("ELSE BRANCH: Invalid credentials alert was NOT displayed");
        }

        ExtentManager.pass("TC_068 completed — IF/WHILE control flow executed successfully");
    }
}
