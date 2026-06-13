package com.framework.tests;

import com.framework.base.BaseTest;
import com.framework.listeners.RetryAnalyzer;
import com.framework.listeners.TestListener;
import com.framework.pages.actions.GlobalSQAActions;
import com.framework.reports.ExtentManager;
import com.framework.testdata.TestDataProvider;
import com.framework.testdata.TestDataProvider.GlobalSQATestData;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

/**
 * TC_065 — Customer Login with Hermoine Granger and Logout
 * GlobalSQA Banking Project (AngularJS Protractor).
 *
 * Steps:
 *   1. Navigate to Banking URL
 *   2. Click Customer Login
 *   3. Select Hermoine Granger from dropdown
 *   4. Click Login
 *   5. Verify Welcome Message
 *   6. Click Logout
 *   7. Execute TC_067 (DemoQA) as nested call (represented as separate test)
 */
@Listeners(TestListener.class)
public class TC065_GlobalSQATest extends BaseTest {

    @Test(
        description = "TC_065: Customer Login with Hermoine Granger and Logout on GlobalSQA",
        retryAnalyzer = RetryAnalyzer.class
    )
    public void tc065_CustomerLoginAndLogout() {
        ExtentManager.assignCategory("GlobalSQA", "Smoke", "Login");
        ExtentManager.assignAuthor("Kartheek S");

        GlobalSQATestData data = TestDataProvider.getGlobalSQATestData();
        GlobalSQAActions page = new GlobalSQAActions();

        // Step 1: Navigate
        page.navigateToGlobalSQA(data.url);

        // Step 2: Click Customer Login
        page.clickCustomerLogin();

        // Step 3: Select customer from dropdown
        page.selectCustomerName(data.username);

        // Step 4: Click Login
        page.clickLogin();

        // Step 5: Verify welcome message
        page.verifyWelcomeMessageContains(data.welcomeMessage);

        // Step 6: Logout
        page.clickLogout();

        ExtentManager.pass("TC_065 completed successfully — customer login and logout verified");
    }
}
