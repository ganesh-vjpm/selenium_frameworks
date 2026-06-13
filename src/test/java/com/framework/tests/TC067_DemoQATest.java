package com.framework.tests;

import com.framework.base.BaseTest;
import com.framework.listeners.RetryAnalyzer;
import com.framework.pages.actions.DemoQAActions;
import com.framework.reports.ExtentManager;
import com.framework.testdata.TestDataProvider;
import com.framework.testdata.TestDataProvider.DemoQATestData;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.framework.listeners.TestListener;

/**
 * TC_067 — DemoQA 138 Steps
 * 138 UI interactions across 20 pages on https://demoqa.com
 *
 * Covers:
 *  - Text Box, Checkbox, Radio Button, Web Tables, Buttons
 *  - Upload/Download, Links, Dynamic Properties
 *  - Alerts, Frames, Nested Frames
 *  - Date Picker, Slider, Tabs, Droppable
 *  - Browser Windows, Book Store Application navigation
 */
@Listeners(TestListener.class)
public class TC067_DemoQATest extends BaseTest {

    @Test(
        description = "TC_067: DemoQA — 138 UI interactions across 20 pages",
        retryAnalyzer = RetryAnalyzer.class
    )
    public void tc067_DemoQA138Steps() {
        ExtentManager.assignCategory("DemoQA", "Regression");
        ExtentManager.assignAuthor("Ganesh");

        DemoQATestData data = TestDataProvider.getDemoQATestData();
        DemoQAActions dqa = new DemoQAActions();

        // ── Step 1: Navigate
        dqa.navigateToDemoQA(data.url);

        // ── Step 2: Verify Link visible
        dqa.verifyElementsLinkVisible();

        // ── Step 3: Click Elements
        dqa.clickElements();

        // ── Step 5: Click Text Box Link
        dqa.clickTextBoxLink();

        // ── Step 6: Verify Page Heading
        dqa.verifyPageHeadingContains(data.expectedText);

        // ── Steps 7-8: Full Name
        dqa.clickFullNameField().enterFullName(data.fullName);

        // ── Steps 9-10: Email
        dqa.clickEmailField().enterEmail(data.email);

        // ── Steps 11-12: Current Address
        dqa.clickCurrentAddressField().enterCurrentAddress(data.currentAddress);

        // ── Steps 13-14: Permanent Address
        dqa.clickPermanentAddressField().enterPermanentAddress(data.permanentAddress);

        // ── Step 15: Submit
        dqa.clickSubmitButton();

        // ── Step 16-17: Verify outputs
        dqa.verifyNameOutputContains(data.expectedText2);
        dqa.verifyEmailOutputVisible();

        // ── Step 18: Click Check Box Link
        dqa.clickCheckBoxLink();

        // ── Step 19: Click Tree Switcher
        dqa.clickTreeSwitcher();

        // ── Step 20: Verify heading
        dqa.verifyCheckBoxHeadingVisible();

        // ── Steps 21-22: Select checkboxes
        dqa.clickSelectHomeCheckbox();
        dqa.clickSelectDocumentsCheckbox();

        // ── Step 23: Verify result
        dqa.verifyResultTextContains(data.expectedText3);

        // ── Steps 24-27: More checkboxes
        dqa.clickTreeNodeSwitcher();
        dqa.clickSelectWordFileCheckbox();
        dqa.clickTreeNodeSwitcher();
        dqa.clickSelectWorkspaceCheckbox();

        // ── Steps 28-29
        dqa.clickTreeSwitcherToggle();
        dqa.clickSelectNotesCheckbox();

        // ── Step 30: Verify selected result
        dqa.verifySelectedResultTextVisible();

        // ── Steps 31-33: Radio Button
        dqa.clickRadioButtonLink();
        dqa.clickYesRadioButton();
        dqa.clickImpressiveRadioButton();

        // ── Step 34: Verify No Radio Button state
        dqa.verifyNoRadioButtonState(data.state);

        // ── Step 35: Verify Impressive selected
        dqa.verifySelectedImpressiveTextVisible();

        // ── Steps 36-38: Web Tables
        dqa.clickRadioButtonLink();
        dqa.clickWebTablesLink();
        dqa.verifyPageHeadingContains("Web Tables");

        // ── Steps 39-52: Add record in Web Tables
        dqa.clickAddButton();
        dqa.clickFirstNameField().enterFirstName(data.firstName);
        dqa.clickLastNameField().enterLastName(data.lastName);
        dqa.clickSearchField();
        dqa.enterEmailInModal(data.email2);
        dqa.clickAgeField().enterAge(data.age);
        dqa.clickSalaryField().enterSalary(data.salary);
        dqa.clickDepartmentField().enterDepartment(data.department);
        dqa.clickSubmitButton();

        // ── Steps 53-56: Search and verify
        dqa.clickSearchField();
        dqa.typeInSearchField(data.email3);
        dqa.clickSubmitButton();
        dqa.verifyWebTablesBodyContains(data.email3);

        // ── Step 57: Pagination
        dqa.clickPaginationControls();

        // ── Step 58: Buttons link
        dqa.clickButtonsLink();

        // ── Steps 59-61: Button interactions
        dqa.doubleClickDoubleClickMeButton();
        dqa.rightClickRightClickMeButton();
        dqa.clickClickMeButton();

        // ── Steps 62-64: Verify messages
        dqa.verifyDoubleClickMessageContains(data.expectedText4);
        dqa.verifyRightClickMessageContains(data.expectedText5);
        dqa.verifyDynamicClickMessageContains(data.expectedText6);

        // ── Step 65: Upload/Download
        dqa.clickUploadDownloadLink();
        dqa.verifyUploadDownloadHeadingVisible();

        // ── Steps 70-71: Links page
        dqa.clickLinksListItem();
        dqa.verifyPageHeadingContains(data.expectedText7);

        // ── Step 72: Home Link
        dqa.clickHomeLink();

        // ── Steps 76-77: Created Link
        dqa.clickCreatedLink();
        dqa.verifyLinkResponseContains(data.expectedText8);

        // ── Steps 78-79: Broken Links
        dqa.clickBrokenLinksImagesLink();
        dqa.verifyPageHeadingContains(data.expectedText9);

        // ── Steps 80-84: Dynamic Properties
        dqa.clickDynamicPropertiesLink();
        dqa.verifyDynamicPropertiesHeadingVisible();
        dqa.clickWillEnable5SecButton();
        dqa.clickColorChangeButton();
        dqa.clickVisibleAfter5SecButton();

        // ── Steps 87-90: Browser Windows
        dqa.clickAlertsFrameWindowsMenu();
        dqa.clickBrowserWindowsLink();
        dqa.clickNewTabButton();
        dqa.verifySampleHeadingContains(data.expectedText10);

        // ── Step 92: Close tab
        dqa.closeTab(Integer.parseInt(data.tabIndex2));

        // ── Steps 92-93: New Window
        dqa.clickNewWindowButton();

        // ── Steps 95-97: New Window Message
        dqa.clickNewWindowMessageButton();
        dqa.verifyBodyContains(data.expectedText11);

        // ── Steps 98-101: Alerts
        dqa.clickAlertsLink();
        dqa.clickAlertButton();
        dqa.clickTimerAlertButton();
        dqa.clickPromptButton();

        // ── Steps 102-109: Frames
        dqa.clickFramesLink();
        dqa.clickNestedFramesLink();
        dqa.verifyNestedFramesHeadingContains(data.expectedText12);

        // ── Steps 111-119: Widgets / Date Picker
        dqa.clickWidgetsMenu();
        dqa.clickDatePickerLink();
        dqa.clickDatePickerMonthYearInput();
        dqa.selectYearFromDropdown(data.year);
        dqa.clickJan25thDateCell();
        dqa.clickDateAndTimePickerInput();
        dqa.clickJune2026Header();
        dqa.clickJuneButton();
        dqa.clickAugustButton();
        dqa.click2026YearButton();
        dqa.click2031YearButton();
        dqa.clickFridayAug1stCell();
        dqa.clickTime0100Option();
        dqa.verifyDateAndTimePickerInputVisible();

        // ── Steps 127-129: Slider
        dqa.clickSliderLink();
        dqa.setSliderValue(data.sliderValue);
        dqa.verifySliderValueVisible();

        // ── Steps 130-138: Tabs
        dqa.clickTabsLink();
        dqa.verifyTabsPageHeadingContains(data.expectedText15);
        dqa.verifyWhatTabVisible();
        dqa.clickOriginTab();
        dqa.verifyOriginFieldContains(data.expectedText16);
        dqa.clickUseTab();
        dqa.verifyUseTabContains(data.expectedText17);
        dqa.clickMoreTab();
        dqa.verifyParagraphContains(data.expectedText18);
        dqa.clickMoreTab();

        // ── Steps 140-143: Interactions / Droppable
        dqa.clickInteractionsMenu();
        dqa.clickDroppableLink();
        dqa.verifySimpleTabVisible();

        // ── Step 143: Book Store
        dqa.clickBookStoreMenu();
        dqa.verifyPageHeadingContains(data.expectedText19);
    }
}
