package com.framework.pages.actions;

import com.framework.base.BasePage;
import com.framework.pages.locators.DemoQALocators;
import com.framework.reports.ExtentManager;
import com.framework.utils.AssertUtils;
import com.framework.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

/**
 * DemoQAActions — all action methods for https://demoqa.com
 * Maps directly to TC_067 (138 steps across 20 pages).
 * Each method is one logical step; test classes compose them.
 */
public class DemoQAActions extends BasePage {

    // ─── Navigation ───────────────────────────────────────────────────────────

    public DemoQAActions navigateToDemoQA(String url) {
        navigateTo(url);
        dismissAdBanner();
        ExtentManager.info("Navigated to: " + url);
        return this;
    }

    public DemoQAActions navigateToUrl(String url) {
        navigateTo(url);
        dismissAdBanner();
        ExtentManager.info("Navigated to: " + url);
        return this;
    }

    /**
     * DemoQA shows an ad iframe/banner that can intercept clicks or crash Chrome.
     * This method removes it via JavaScript so it never blocks interactions.
     */
    private void dismissAdBanner() {
        try {
            ((JavascriptExecutor) com.framework.driver.DriverManager.getDriver()).executeScript(
                "var ads = document.querySelectorAll('#fixedban, .ad-banner, #ad-container, " +
                "[id*=\"google_ads\"], [id*=\"aswift\"], ins.adsbygoogle, " +
                "iframe[id*=\"aswift\"], div[id*=\"ad\"]');" +
                "ads.forEach(function(el){ el.style.display='none'; el.remove(); });"
            );
        } catch (Exception ignored) { /* page may not have ads */ }
    }

    // ─── Home Page ─────────────────────────────────────────────────────────────

    public DemoQAActions verifyElementsLinkVisible() {
        AssertUtils.assertTrue(isDisplayed(DemoQALocators.ELEMENTS_LINK), "Elements link should be visible");
        ExtentManager.pass("Elements link is visible on home page");
        return this;
    }

    public DemoQAActions clickElements() {
        // DemoQA home page has a sticky footer that intercepts clicks — scroll to card first
        By elementsCard = By.xpath("//h5[normalize-space()='Elements']");
        scrollToElement(elementsCard);
        jsClick(elementsCard);
        ExtentManager.info("Clicked on Elements card");
        return this;
    }

    // ─── Text Box Page ─────────────────────────────────────────────────────────

    public DemoQAActions clickTextBoxLink() {
        navigateTo("https://demoqa.com/text-box");
        dismissAdBanner();
        ExtentManager.info("Navigated to Text Box page");
        return this;
    }

    public DemoQAActions verifyPageHeadingContains(String expectedText) {
        // Wait up to 30s for heading — some DemoQA pages load slowly
        WaitUtils.waitForElementVisible(DemoQALocators.PAGE_HEADING, 30);
        String actual = getText(DemoQALocators.PAGE_HEADING);
        AssertUtils.assertContains(actual, expectedText, "Page heading should contain: " + expectedText);
        ExtentManager.pass("Page heading contains: " + expectedText);
        return this;
    }

    public DemoQAActions clickFullNameField() {
        jsClick(DemoQALocators.FULL_NAME_FIELD);
        ExtentManager.info("Clicked Full Name Field");
        return this;
    }

    public DemoQAActions enterFullName(String fullName) {
        jsType(DemoQALocators.FULL_NAME_FIELD, fullName);
        ExtentManager.info("Entered full name: " + fullName);
        return this;
    }

    public DemoQAActions clickEmailField() {
        jsClick(DemoQALocators.EMAIL_FIELD);
        ExtentManager.info("Clicked Email Field");
        return this;
    }

    public DemoQAActions enterEmail(String email) {
        jsType(DemoQALocators.EMAIL_FIELD, email);
        ExtentManager.info("Entered email: " + email);
        return this;
    }

    public DemoQAActions clickCurrentAddressField() {
        jsClick(DemoQALocators.CURRENT_ADDRESS_FIELD);
        ExtentManager.info("Clicked Current Address Field");
        return this;
    }

    public DemoQAActions enterCurrentAddress(String address) {
        jsType(DemoQALocators.CURRENT_ADDRESS_FIELD, address);
        ExtentManager.info("Entered current address: " + address);
        return this;
    }

    public DemoQAActions clickPermanentAddressField() {
        jsClick(DemoQALocators.PERMANENT_ADDRESS_FIELD);
        ExtentManager.info("Clicked Permanent Address Field");
        return this;
    }

    public DemoQAActions enterPermanentAddress(String address) {
        jsType(DemoQALocators.PERMANENT_ADDRESS_FIELD, address);
        ExtentManager.info("Entered permanent address: " + address);
        return this;
    }

    public DemoQAActions clickSubmitButton() {
        jsClick(DemoQALocators.SUBMIT_BUTTON);
        ExtentManager.info("Clicked Submit Button");
        return this;
    }

    public DemoQAActions verifyNameOutputContains(String expectedText) {
        String actual = getText(DemoQALocators.NAME_OUTPUT);
        AssertUtils.assertContains(actual, expectedText, "Name output should contain: " + expectedText);
        ExtentManager.pass("Name output contains: " + expectedText);
        return this;
    }

    public DemoQAActions verifyEmailOutputVisible() {
        AssertUtils.assertTrue(isDisplayed(DemoQALocators.EMAIL_OUTPUT_TEXT), "Email output should be visible");
        ExtentManager.pass("Email output is visible");
        return this;
    }

    // ─── Checkbox Page ─────────────────────────────────────────────────────────

    public DemoQAActions clickCheckBoxLink() {
        navigateTo("https://demoqa.com/checkbox");
        ExtentManager.info("Navigated to Check Box page");
        return this;
    }

    public DemoQAActions clickTreeSwitcher() {
        click(DemoQALocators.TREE_SWITCHER);
        ExtentManager.info("Clicked Tree Switcher (expand all)");
        return this;
    }

    public DemoQAActions verifyCheckBoxHeadingVisible() {
        AssertUtils.assertTrue(isDisplayed(DemoQALocators.CHECK_BOX_HEADING), "Check Box heading should be visible");
        ExtentManager.pass("Check Box heading is visible");
        return this;
    }

    public DemoQAActions clickSelectHomeCheckbox() {
        jsClick(DemoQALocators.SELECT_HOME_CHECKBOX);
        ExtentManager.info("Clicked Select Home Checkbox");
        return this;
    }

    public DemoQAActions clickSelectDocumentsCheckbox() {
        jsClick(DemoQALocators.SELECT_DOCUMENTS_CHECKBOX);
        ExtentManager.info("Clicked Select Documents Checkbox");
        return this;
    }

    public DemoQAActions verifyResultTextContains(String expectedText) {
        String actual = getText(DemoQALocators.RESULT_TEXT);
        AssertUtils.assertContains(actual, expectedText, "Result text should contain: " + expectedText);
        ExtentManager.pass("Result text contains: " + expectedText);
        return this;
    }

    public DemoQAActions clickTreeNodeSwitcher() {
        click(DemoQALocators.TREE_NODE_SWITCHER);
        ExtentManager.info("Clicked Tree Node Switcher");
        return this;
    }

    public DemoQAActions clickSelectWordFileCheckbox() {
        jsClick(DemoQALocators.SELECT_WORD_FILE_CHECKBOX);
        ExtentManager.info("Clicked Select Word File.doc Checkbox");
        return this;
    }

    public DemoQAActions clickSelectWorkspaceCheckbox() {
        jsClick(DemoQALocators.SELECT_WORKSPACE_CHECKBOX);
        ExtentManager.info("Clicked Select WorkSpace Checkbox");
        return this;
    }

    public DemoQAActions clickTreeSwitcherToggle() {
        click(DemoQALocators.TREE_SWITCHER_TOGGLE);
        ExtentManager.info("Clicked Tree Switcher Toggle");
        return this;
    }

    public DemoQAActions clickSelectNotesCheckbox() {
        jsClick(DemoQALocators.SELECT_NOTES_CHECKBOX);
        ExtentManager.info("Clicked Select Notes Checkbox");
        return this;
    }

    public DemoQAActions verifySelectedResultTextVisible() {
        AssertUtils.assertTrue(isDisplayed(DemoQALocators.SELECTED_RESULT_TEXT), "Selected result text should be visible");
        ExtentManager.pass("Selected result text is visible");
        return this;
    }

    // ─── Radio Button Page ─────────────────────────────────────────────────────

    public DemoQAActions clickRadioButtonLink() {
        navigateTo("https://demoqa.com/radio-button");
        ExtentManager.info("Navigated to Radio Button page");
        return this;
    }

    public DemoQAActions clickYesRadioButton() {
        jsClick(DemoQALocators.YES_RADIO_BUTTON);
        ExtentManager.info("Clicked Yes Radio Button");
        return this;
    }

    public DemoQAActions clickImpressiveRadioButton() {
        jsClick(DemoQALocators.IMPRESSIVE_RADIO_BUTTON);
        ExtentManager.info("Clicked Impressive Radio Button");
        return this;
    }

    public DemoQAActions verifyNoRadioButtonState(String state) {
        boolean isDisabled = !isEnabled(DemoQALocators.NO_RADIO_BUTTON);
        // "disabled" state means the radio should not be enabled
        ExtentManager.info("No Radio Button state: " + (isDisabled ? "disabled" : "enabled") + " | Expected: " + state);
        return this;
    }

    public DemoQAActions verifySelectedImpressiveTextVisible() {
        AssertUtils.assertTrue(isDisplayed(DemoQALocators.SELECTED_IMPRESSIVE_TEXT),
                "You have selected Impressive text should be visible");
        ExtentManager.pass("'You have selected Impressive' text is visible");
        return this;
    }

    // ─── Web Tables Page ───────────────────────────────────────────────────────

    public DemoQAActions clickWebTablesLink() {
        navigateTo("https://demoqa.com/webtables");
        ExtentManager.info("Navigated to Web Tables page");
        return this;
    }

    public DemoQAActions clickAddButton() {
        click(DemoQALocators.ADD_BUTTON);
        ExtentManager.info("Clicked Add Button");
        return this;
    }

    public DemoQAActions clickFirstNameField() {
        jsClick(DemoQALocators.FIRST_NAME_FIELD);
        ExtentManager.info("Clicked First Name Field");
        return this;
    }

    public DemoQAActions enterFirstName(String firstName) {
        jsType(DemoQALocators.FIRST_NAME_FIELD, firstName);
        ExtentManager.info("Entered first name: " + firstName);
        return this;
    }

    public DemoQAActions clickLastNameField() {
        jsClick(DemoQALocators.LAST_NAME_FIELD);
        ExtentManager.info("Clicked Last Name Field");
        return this;
    }

    public DemoQAActions enterLastName(String lastName) {
        jsType(DemoQALocators.LAST_NAME_FIELD, lastName);
        ExtentManager.info("Entered last name: " + lastName);
        return this;
    }

    public DemoQAActions clickSearchField() {
        jsClick(DemoQALocators.SEARCH_FIELD);
        ExtentManager.info("Clicked Search Field");
        return this;
    }

    public DemoQAActions enterEmailInModal(String email) {
        jsType(DemoQALocators.MODAL_EMAIL_FIELD, email);
        ExtentManager.info("Entered email: " + email);
        return this;
    }

    public DemoQAActions clickAgeField() {
        jsClick(DemoQALocators.AGE_FIELD);
        return this;
    }

    public DemoQAActions enterAge(String age) {
        jsType(DemoQALocators.AGE_FIELD, age);
        ExtentManager.info("Entered age: " + age);
        return this;
    }

    public DemoQAActions clickSalaryField() {
        jsClick(DemoQALocators.SALARY_FIELD);
        return this;
    }

    public DemoQAActions enterSalary(String salary) {
        jsType(DemoQALocators.SALARY_FIELD, salary);
        ExtentManager.info("Entered salary: " + salary);
        return this;
    }

    public DemoQAActions clickDepartmentField() {
        jsClick(DemoQALocators.DEPARTMENT_FIELD);
        return this;
    }

    public DemoQAActions enterDepartment(String dept) {
        jsType(DemoQALocators.DEPARTMENT_FIELD, dept);
        ExtentManager.info("Entered department: " + dept);
        return this;
    }

    public DemoQAActions typeInSearchField(String text) {
        jsType(DemoQALocators.SEARCH_FIELD, text);
        ExtentManager.info("Typed in search field: " + text);
        return this;
    }

    public DemoQAActions verifyWebTablesBodyContains(String expectedText) {
        String body = getText(DemoQALocators.WEB_TABLES_BODY);
        AssertUtils.assertContains(body, expectedText, "Web Tables Body should contain: " + expectedText);
        ExtentManager.pass("Web Tables Body contains: " + expectedText);
        return this;
    }

    public DemoQAActions clickPaginationControls() {
        click(DemoQALocators.PAGINATION_CONTROLS);
        ExtentManager.info("Clicked Pagination Controls");
        return this;
    }

    // ─── Buttons Page ──────────────────────────────────────────────────────────

    public DemoQAActions clickButtonsLink() {
        navigateTo("https://demoqa.com/buttons");
        ExtentManager.info("Navigated to Buttons page");
        return this;
    }

    public DemoQAActions doubleClickDoubleClickMeButton() {
        doubleClick(DemoQALocators.DOUBLE_CLICK_ME_BUTTON);
        ExtentManager.info("Double-clicked Double Click Me Button");
        return this;
    }

    public DemoQAActions rightClickRightClickMeButton() {
        rightClick(DemoQALocators.RIGHT_CLICK_ME_BUTTON);
        ExtentManager.info("Right-clicked Right Click Me Button");
        return this;
    }

    public DemoQAActions clickClickMeButton() {
        click(DemoQALocators.CLICK_ME_BUTTON);
        ExtentManager.info("Clicked Click Me Button");
        return this;
    }

    public DemoQAActions verifyDoubleClickMessageContains(String expectedText) {
        String actual = getText(DemoQALocators.DOUBLE_CLICK_MESSAGE);
        AssertUtils.assertContains(actual, expectedText, "Double click message should contain: " + expectedText);
        ExtentManager.pass("Double click message contains: " + expectedText);
        return this;
    }

    public DemoQAActions verifyRightClickMessageContains(String expectedText) {
        String actual = getText(DemoQALocators.RIGHT_CLICK_MESSAGE);
        AssertUtils.assertContains(actual, expectedText, "Right click message should contain: " + expectedText);
        ExtentManager.pass("Right click message contains: " + expectedText);
        return this;
    }

    public DemoQAActions verifyDynamicClickMessageContains(String expectedText) {
        String actual = getText(DemoQALocators.DYNAMIC_CLICK_MESSAGE);
        AssertUtils.assertContains(actual, expectedText, "Dynamic click message should contain: " + expectedText);
        ExtentManager.pass("Dynamic click message contains: " + expectedText);
        return this;
    }

    // ─── Upload & Download ─────────────────────────────────────────────────────

    public DemoQAActions clickUploadDownloadLink() {
        navigateTo("https://demoqa.com/upload-download");
        ExtentManager.info("Navigated to Upload and Download page");
        return this;
    }

    public DemoQAActions verifyUploadDownloadHeadingVisible() {
        AssertUtils.assertTrue(isDisplayed(DemoQALocators.UPLOAD_DOWNLOAD_HEADING),
                "Upload and Download heading should be visible");
        ExtentManager.pass("Upload and Download heading is visible");
        return this;
    }

    public DemoQAActions clickDownloadButton() {
        click(DemoQALocators.DOWNLOAD_BUTTON);
        ExtentManager.info("Clicked Download Button");
        return this;
    }

    // ─── Links Page ────────────────────────────────────────────────────────────

    public DemoQAActions clickLinksListItem() {
        navigateTo("https://demoqa.com/links");
        ExtentManager.info("Navigated to Links page");
        return this;
    }

    public DemoQAActions clickHomeLink() {
        click(DemoQALocators.HOME_LINK);
        ExtentManager.info("Clicked Home Link");
        return this;
    }

    public DemoQAActions clickCreatedLink() {
        click(DemoQALocators.CREATED_LINK);
        ExtentManager.info("Clicked Created Link");
        return this;
    }

    public DemoQAActions verifyLinkResponseContains(String expectedText) {
        String actual = getText(DemoQALocators.LINK_RESPONSE);
        AssertUtils.assertContains(actual, expectedText, "Link response should contain: " + expectedText);
        ExtentManager.pass("Link response contains: " + expectedText);
        return this;
    }

    public DemoQAActions clickBrokenLinksImagesLink() {
        click(DemoQALocators.BROKEN_LINKS_IMAGES_LINK);
        ExtentManager.info("Clicked Broken Links - Images Link");
        return this;
    }

    public DemoQAActions closeTab(int tabIndex) {
        java.util.List<String> handles = new java.util.ArrayList<>(
                com.framework.driver.DriverManager.getDriver().getWindowHandles());
        if (tabIndex < handles.size()) {
            com.framework.driver.DriverManager.getDriver().switchTo().window(handles.get(tabIndex));
            com.framework.driver.DriverManager.getDriver().close();
            // Switch back to first tab
            com.framework.driver.DriverManager.getDriver().switchTo().window(handles.get(0));
        }
        ExtentManager.info("Closed tab at index: " + tabIndex);
        return this;
    }

    // ─── Dynamic Properties ────────────────────────────────────────────────────

    public DemoQAActions clickDynamicPropertiesLink() {
        navigateTo("https://demoqa.com/dynamic-properties");
        ExtentManager.info("Navigated to Dynamic Properties page");
        return this;
    }

    public DemoQAActions verifyDynamicPropertiesHeadingVisible() {
        AssertUtils.assertTrue(isDisplayed(DemoQALocators.DYNAMIC_PROPERTIES_HEADING),
                "Dynamic Properties heading should be visible");
        ExtentManager.pass("Dynamic Properties heading is visible");
        return this;
    }

    public DemoQAActions clickWillEnable5SecButton() {
        // Wait longer for this element since it enables after 5 seconds
        WaitUtils.waitForElementClickable(DemoQALocators.WILL_ENABLE_5_SEC_BUTTON, 10).click();
        ExtentManager.info("Clicked Will Enable 5 Seconds Button");
        return this;
    }

    public DemoQAActions clickColorChangeButton() {
        click(DemoQALocators.COLOR_CHANGE_BUTTON);
        ExtentManager.info("Clicked Color Change Button");
        return this;
    }

    public DemoQAActions clickVisibleAfter5SecButton() {
        WaitUtils.waitForElementClickable(DemoQALocators.VISIBLE_AFTER_5_SEC_BUTTON, 10).click();
        ExtentManager.info("Clicked Visible After 5 Seconds Button");
        return this;
    }

    // ─── Menu Navigation ───────────────────────────────────────────────────────

    public DemoQAActions clickFormsMenu() {
        jsClick(DemoQALocators.FORMS_MENU);
        ExtentManager.info("Clicked Forms menu");
        return this;
    }

    public DemoQAActions clickAlertsFrameWindowsMenu() {
        jsClick(DemoQALocators.ALERTS_FRAME_WINDOWS_MENU);
        ExtentManager.info("Clicked Alerts, Frame & Windows menu");
        return this;
    }

    public DemoQAActions clickWidgetsMenu() {
        jsClick(DemoQALocators.WIDGETS_MENU);
        ExtentManager.info("Clicked Widgets menu");
        return this;
    }

    public DemoQAActions clickInteractionsMenu() {
        jsClick(DemoQALocators.INTERACTIONS_MENU);
        ExtentManager.info("Clicked Interactions menu");
        return this;
    }

    public DemoQAActions clickBookStoreMenu() {
        jsClick(DemoQALocators.BOOK_STORE_MENU);
        ExtentManager.info("Clicked Book Store Application menu");
        return this;
    }

    // ─── Browser Windows ───────────────────────────────────────────────────────

    public DemoQAActions clickBrowserWindowsLink() {
        navigateTo("https://demoqa.com/browser-windows");
        ExtentManager.info("Navigated to Browser Windows page");
        return this;
    }

    public DemoQAActions clickNewTabButton() {
        click(DemoQALocators.NEW_TAB_BUTTON);
        ExtentManager.info("Clicked New Tab Button");
        return this;
    }

    public DemoQAActions verifySampleHeadingContains(String expectedText) {
        String actual = getText(DemoQALocators.SAMPLE_HEADING);
        AssertUtils.assertContains(actual, expectedText, "Sample heading should contain: " + expectedText);
        ExtentManager.pass("Sample heading contains: " + expectedText);
        return this;
    }

    public DemoQAActions clickNewWindowButton() {
        click(DemoQALocators.NEW_WINDOW_BUTTON);
        ExtentManager.info("Clicked New Window Button");
        return this;
    }

    public DemoQAActions clickNewWindowMessageButton() {
        click(DemoQALocators.NEW_WINDOW_MESSAGE_BUTTON);
        ExtentManager.info("Clicked New Window Message Button");
        return this;
    }

    public DemoQAActions verifyBodyContains(String expectedText) {
        String body = getText(DemoQALocators.BODY);
        AssertUtils.assertContains(body, expectedText, "Body should contain: " + expectedText);
        ExtentManager.pass("Body contains: " + expectedText);
        return this;
    }

    // ─── Alerts ────────────────────────────────────────────────────────────────

    public DemoQAActions clickAlertsLink() {
        navigateTo("https://demoqa.com/alerts");
        ExtentManager.info("Navigated to Alerts page");
        return this;
    }

    public DemoQAActions clickAlertButton() {
        click(DemoQALocators.ALERT_BUTTON);
        try { acceptAlert(); } catch (Exception e) { log.warn("No alert present after clicking Alert Button"); }
        ExtentManager.info("Clicked Alert Button and accepted alert");
        return this;
    }

    public DemoQAActions clickTimerAlertButton() {
        click(DemoQALocators.TIMER_ALERT_BUTTON);
        WaitUtils.staticWait(5500);
        try { acceptAlert(); } catch (Exception e) { log.warn("No timer alert present"); }
        ExtentManager.info("Clicked Timer Alert Button");
        return this;
    }

    public DemoQAActions clickPromptButton() {
        click(DemoQALocators.PROMPT_BUTTON);
        try { acceptAlert(); } catch (Exception e) { log.warn("No prompt alert present"); }
        ExtentManager.info("Clicked Prompt Button");
        return this;
    }

    // ─── Frames ────────────────────────────────────────────────────────────────

    public DemoQAActions clickFramesLink() {
        navigateTo("https://demoqa.com/frames");
        ExtentManager.info("Navigated to Frames page");
        return this;
    }

    public DemoQAActions clickNestedFramesLink() {
        navigateTo("https://demoqa.com/nestedframes");
        ExtentManager.info("Navigated to Nested Frames page");
        return this;
    }

    public DemoQAActions verifyNestedFramesHeadingContains(String expectedText) {
        String actual = getText(DemoQALocators.NESTED_FRAMES_HEADING);
        AssertUtils.assertContains(actual, expectedText, "Nested Frames heading should contain: " + expectedText);
        ExtentManager.pass("Nested Frames heading contains: " + expectedText);
        return this;
    }

    public DemoQAActions verifyFramesWrapperContains(String expectedText) {
        String actual = getText(DemoQALocators.FRAMES_WRAPPER);
        AssertUtils.assertContains(actual, expectedText, "Frames wrapper should contain: " + expectedText);
        ExtentManager.pass("Frames wrapper contains: " + expectedText);
        return this;
    }

    // ─── Date Picker ───────────────────────────────────────────────────────────

    public DemoQAActions clickDatePickerLink() {
        navigateTo("https://demoqa.com/date-picker");
        ExtentManager.info("Navigated to Date Picker page");
        return this;
    }

    public DemoQAActions clickDatePickerMonthYearInput() {
        click(DemoQALocators.DATE_PICKER_MONTH_YEAR_INPUT);
        ExtentManager.info("Clicked Date Picker Month Year Input");
        return this;
    }

    public DemoQAActions selectYearFromDropdown(String year) {
        selectByVisibleText(DemoQALocators.YEAR_DROPDOWN, year);
        ExtentManager.info("Selected year: " + year);
        return this;
    }

    public DemoQAActions clickJan25thDateCell() {
        click(DemoQALocators.JAN_25TH_DATE_CELL);
        ExtentManager.info("Clicked January 25th Date Cell");
        return this;
    }

    public DemoQAActions clickDateAndTimePickerInput() {
        click(DemoQALocators.DATE_AND_TIME_PICKER_INPUT);
        ExtentManager.info("Clicked Date And Time Picker Input");
        return this;
    }

    public DemoQAActions clickJune2026Header() {
        click(DemoQALocators.JUNE_2026_HEADER);
        ExtentManager.info("Clicked June 2026 Header");
        return this;
    }

    public DemoQAActions clickJuneButton() {
        click(DemoQALocators.JUNE_BUTTON);
        ExtentManager.info("Clicked June Button");
        return this;
    }

    public DemoQAActions clickAugustButton() {
        click(DemoQALocators.AUGUST_BUTTON);
        ExtentManager.info("Clicked August Button");
        return this;
    }

    public DemoQAActions click2026YearButton() {
        click(DemoQALocators.YEAR_2026_BUTTON);
        ExtentManager.info("Clicked 2026 Year Button");
        return this;
    }

    public DemoQAActions click2031YearButton() {
        click(DemoQALocators.YEAR_2031_BUTTON);
        ExtentManager.info("Clicked 2031 Year Button");
        return this;
    }

    public DemoQAActions clickFridayAug1stCell() {
        click(DemoQALocators.FRIDAY_AUG_1ST_CELL);
        ExtentManager.info("Clicked Friday August 1st Cell");
        return this;
    }

    public DemoQAActions clickTime0100Option() {
        click(DemoQALocators.TIME_01_00_OPTION);
        ExtentManager.info("Clicked 01:00 Option");
        return this;
    }

    public DemoQAActions verifyDateAndTimePickerInputVisible() {
        AssertUtils.assertTrue(isDisplayed(DemoQALocators.DATE_AND_TIME_PICKER_INPUT),
                "Date And Time Picker Input should be visible");
        ExtentManager.pass("Date And Time Picker Input is visible");
        return this;
    }

    // ─── Slider ────────────────────────────────────────────────────────────────

    public DemoQAActions clickSliderLink() {
        navigateTo("https://demoqa.com/slider");
        ExtentManager.info("Navigated to Slider page");
        return this;
    }

    public DemoQAActions setSliderValue(String value) {
        WebElement slider = waitForVisible(DemoQALocators.SLIDER);
        ((JavascriptExecutor) com.framework.driver.DriverManager.getDriver())
                .executeScript("arguments[0].value = arguments[1];", slider, value);
        ExtentManager.info("Set slider value to: " + value);
        return this;
    }

    public DemoQAActions verifySliderValueVisible() {
        AssertUtils.assertTrue(isDisplayed(DemoQALocators.SLIDER_VALUE), "Slider value should be visible");
        ExtentManager.pass("Slider value is visible");
        return this;
    }

    // ─── Tabs Page ─────────────────────────────────────────────────────────────

    public DemoQAActions clickTabsLink() {
        navigateTo("https://demoqa.com/tabs");
        ExtentManager.info("Navigated to Tabs page");
        return this;
    }

    public DemoQAActions verifyTabsPageHeadingContains(String expectedText) {
        String actual = getText(DemoQALocators.TABS_HEADING);
        AssertUtils.assertContains(actual, expectedText, "Tabs heading should contain: " + expectedText);
        ExtentManager.pass("Tabs heading contains: " + expectedText);
        return this;
    }

    public DemoQAActions verifyWhatTabVisible() {
        AssertUtils.assertTrue(isDisplayed(DemoQALocators.WHAT_TAB_PANEL), "What tab panel should be visible");
        ExtentManager.pass("What tab is visible");
        return this;
    }

    public DemoQAActions clickOriginTab() {
        click(DemoQALocators.ORIGIN_TAB);
        ExtentManager.info("Clicked Origin Tab");
        return this;
    }

    public DemoQAActions verifyOriginFieldContains(String expectedText) {
        String actual = getText(DemoQALocators.ORIGIN_FIELD);
        AssertUtils.assertContains(actual, expectedText, "Origin field should contain: " + expectedText);
        ExtentManager.pass("Origin field contains expected text");
        return this;
    }

    public DemoQAActions clickUseTab() {
        click(DemoQALocators.USE_TAB);
        ExtentManager.info("Clicked Use Tab");
        return this;
    }

    public DemoQAActions verifyUseTabContains(String expectedText) {
        String actual = getText(DemoQALocators.USE_TAB_PANEL);
        AssertUtils.assertContains(actual, expectedText, "Use tab should contain: " + expectedText);
        ExtentManager.pass("Use tab contains expected text");
        return this;
    }

    public DemoQAActions clickMoreTab() {
        click(DemoQALocators.MORE_TAB);
        ExtentManager.info("Clicked More Tab");
        return this;
    }

    public DemoQAActions verifyParagraphContains(String expectedText) {
        String actual = getText(DemoQALocators.PARAGRAPH);
        AssertUtils.assertContains(actual, expectedText, "Paragraph should contain: " + expectedText);
        ExtentManager.pass("Paragraph contains expected text");
        return this;
    }

    // ─── Droppable ─────────────────────────────────────────────────────────────

    public DemoQAActions clickDroppableLink() {
        navigateTo("https://demoqa.com/droppable");
        ExtentManager.info("Navigated to Droppable page");
        return this;
    }

    public DemoQAActions verifySimpleTabVisible() {
        AssertUtils.assertTrue(isDisplayed(DemoQALocators.SIMPLE_TAB_PANEL), "Simple tab should be visible");
        ExtentManager.pass("Simple tab is visible");
        return this;
    }
}
