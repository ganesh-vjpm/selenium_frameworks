package com.framework.pages.locators;

import org.openqa.selenium.By;

/**
 * DemoQALocators — all element locators for https://demoqa.com
 * Sourced from the "Objects" sheet, TC_067.
 * Primary selectors use XPath translated from Playwright locators.
 *
 * Locator priority: ID/Attribute > Role-based XPath > Text-based XPath
 */
public final class DemoQALocators {

    private DemoQALocators() {}

    // ─── Home Page ─────────────────────────────────────────────────────────────
    /** Link → getByRole('link', { name: 'Elements' }) */
    public static final By ELEMENTS_LINK =
            By.xpath("//a[normalize-space(.)='Elements'] | //a[normalize-space(.)='Elements' and contains(@href,'/elements')]");

    // ─── Elements Menu ─────────────────────────────────────────────────────────
    /** elements nav item → //a[@href="/elements"] */
    public static final By ELEMENTS_NAV_ITEM = By.xpath("//div[@class='card mt-4 top-card']//h5[normalize-space()='Elements']/ancestor::div[@class='card mt-4 top-card'] | //a[@href='/elements']");

    /** Text Box Link → getByRole('link', { name: 'Text Box' }) */
    public static final By TEXT_BOX_LINK = By.xpath("//a[@href='/text-box']");

    /** Check Box Link → getByRole('link', { name: 'Check Box' }) */
    public static final By CHECK_BOX_LINK =
            By.xpath("//a[contains(text(),'Check Box') or contains(@aria-label,'Check Box')]");

    /** Radio Button Link */
    public static final By RADIO_BUTTON_LINK =
            By.xpath("//a[contains(text(),'Radio Button') or contains(@aria-label,'Radio Button')]");

    /** Web Tables Link */
    public static final By WEB_TABLES_LINK =
            By.xpath("//a[contains(text(),'Web Tables') or contains(@aria-label,'Web Tables')]");

    /** Buttons Link */
    public static final By BUTTONS_LINK =
            By.xpath("//a[contains(text(),'Buttons') or contains(@aria-label,'Buttons')]");

    /** Upload and Download Link */
    public static final By UPLOAD_DOWNLOAD_LINK =
            By.xpath("//a[contains(text(),'Upload and Download') or contains(@aria-label,'Upload and Download')]");

    /** Links List Item → exact match 'Links' */
    public static final By LINKS_LIST_ITEM =
            By.xpath("//a[normalize-space(.)='Links']");

    /** Dynamic Properties Link */
    public static final By DYNAMIC_PROPERTIES_LINK = By.xpath("//a[@href='/dynamic-properties']");

    // ─── Text Box Page ─────────────────────────────────────────────────────────
    /** Page Heading — DemoQA uses h1.text-center for page titles */
    public static final By PAGE_HEADING = By.xpath("//h1[contains(@class,'text-center')] | //*[contains(@class,'main-header')]");

    /** Full Name Field → getByRole('textbox', { name: 'Full Name' }) */
    public static final By FULL_NAME_FIELD = By.id("userName");

    /** Email Field → getByRole('textbox', { name: 'name@example.com' }) */
    public static final By EMAIL_FIELD =
            By.xpath("//input[contains(@aria-label,'Email') or contains(@placeholder,'Email') or @id='userEmail']");

    /** Current Address Field */
    public static final By CURRENT_ADDRESS_FIELD =
            By.xpath("//textarea[contains(@aria-label,'Current Address') or contains(@placeholder,'Current Address') or @id='currentAddress']");

    /** Permanent Address Field → locator('#permanentAddress') */
    public static final By PERMANENT_ADDRESS_FIELD = By.id("permanentAddress");

    /** Submit Button → getByRole('button', { name: 'Submit' }) */
    public static final By SUBMIT_BUTTON =
            By.xpath("//button[contains(text(),'Submit') or contains(@aria-label,'Submit')]");

    /** Name Output → //*[@id="name"] */
    public static final By NAME_OUTPUT = By.id("name");

    /** Email Output Text → //*[@id="email"] */
    public static final By EMAIL_OUTPUT_TEXT = By.id("email");

    // ─── Checkbox Page ─────────────────────────────────────────────────────────
    /** Tree Switcher → locator('.rc-tree-switcher') */
    public static final By TREE_SWITCHER = By.cssSelector(".rc-tree-switcher");

    /** Check Box Heading */
    public static final By CHECK_BOX_HEADING =
            By.xpath("//div[@class='main-header' and contains(text(),'Check Box')]");

    /** Select Home Checkbox → getByRole('checkbox', { name: 'Select Home' }) */
    public static final By SELECT_HOME_CHECKBOX =
            By.xpath("//input[contains(@aria-label,'Home') or @title='Select Home']");

    /** Select Documents Checkbox */
    public static final By SELECT_DOCUMENTS_CHECKBOX =
            By.xpath("//span[@aria-label='Select Documents']");

    /** Result Text → //*[@id="result"] */
    public static final By RESULT_TEXT = By.id("result");

    /** Tree Node Switcher */
    public static final By TREE_NODE_SWITCHER =
            By.cssSelector(".rc-tree-treenode.rc-tree-treenode-switcher-close.rc-tree-treenode-checkbox-checked.rc-tree-treenode-leaf-last > .rc-tree-switcher");

    /** Select Word File.doc Checkbox */
    public static final By SELECT_WORD_FILE_CHECKBOX =
            By.xpath("//input[contains(@aria-label,'Word File.doc') or @title='Select Word File.doc']");

    /** Select WorkSpace Checkbox */
    public static final By SELECT_WORKSPACE_CHECKBOX =
            By.xpath("//span[@aria-label='Select WorkSpace'] | //*[@id='root']/div/div/div/div[2]/div[1]/div[1]/div[3]/div/div/div/div[4]/span[3]");

    /** Tree Switcher Toggle */
    public static final By TREE_SWITCHER_TOGGLE =
            By.cssSelector(".rc-tree-switcher.rc-tree-switcher_close");

    /** Select Notes Checkbox */
    public static final By SELECT_NOTES_CHECKBOX =
            By.xpath("//input[contains(@aria-label,'Notes') or @title='Select Notes']");

    /** Selected Result Text */
    public static final By SELECTED_RESULT_TEXT =
            By.xpath("//*[@id='result']/span[1]");

    // ─── Radio Button Page ─────────────────────────────────────────────────────
    /** Yes Radio Button → getByRole('radio', { name: 'Yes' }) */
    public static final By YES_RADIO_BUTTON =
            By.xpath("//input[contains(@aria-label,'Yes') or @id='yesRadio']");

    /** Impressive Radio Button */
    public static final By IMPRESSIVE_RADIO_BUTTON =
            By.xpath("//input[contains(@aria-label,'Impressive') or @id='impressiveRadio']");

    /** No Radio Button → locator('div').filter({ hasText: /^No$/ }) + //input[@id="noRadio"] */
    public static final By NO_RADIO_BUTTON = By.id("noRadio");

    /** You Have Selected Impressive Text */
    public static final By SELECTED_IMPRESSIVE_TEXT =
            By.xpath("//p[contains(normalize-space(.),'You have selected Impressive')]");

    // ─── Web Tables Page ───────────────────────────────────────────────────────
    /** Add Button → //*[@id="addNewRecordButton"] */
    public static final By ADD_BUTTON = By.id("addNewRecordButton");

    /** First Name Field */
    public static final By FIRST_NAME_FIELD =
            By.xpath("//input[@placeholder='First Name' or @id='firstName']");

    /** Last Name Field */
    public static final By LAST_NAME_FIELD =
            By.xpath("//input[@placeholder='Last Name' or @id='lastName']");

    /** Search Field (inside modal) */
    public static final By SEARCH_FIELD =
            By.xpath("//input[@id='searchBox' or @placeholder='Type to search']");

    /** Email Field (inside modal) */
    public static final By MODAL_EMAIL_FIELD =
            By.xpath("//input[@placeholder='name@example.com' or @id='userEmail']");

    /** Age Field */
    public static final By AGE_FIELD =
            By.xpath("//input[@placeholder='Age' or @id='age']");

    /** Salary Field */
    public static final By SALARY_FIELD =
            By.xpath("//input[@placeholder='Salary' or @id='salary']");

    /** Department Field */
    public static final By DEPARTMENT_FIELD =
            By.xpath("//input[@placeholder='Department' or @id='department']");

    /** Web Tables Body - specific row */
    public static final By WEB_TABLES_BODY =
            By.xpath("//*[@id='root']/div/div/div/div[2]/div[1]/div[2]/table/tbody");

    /** Pagination Controls */
    public static final By PAGINATION_CONTROLS =
            By.xpath("//div[contains(@class,'pagination')]");

    // ─── Buttons Page ──────────────────────────────────────────────────────────
    /** Double Click Me Button */
    public static final By DOUBLE_CLICK_ME_BUTTON =
            By.xpath("//button[normalize-space(.)='Double Click Me']");

    /** Right Click Me Button */
    public static final By RIGHT_CLICK_ME_BUTTON =
            By.xpath("//button[normalize-space(.)='Right Click Me']");

    /** Click Me Button (exact) */
    public static final By CLICK_ME_BUTTON =
            By.xpath("//button[normalize-space(.)='Click Me']");

    /** Double Click Message */
    public static final By DOUBLE_CLICK_MESSAGE = By.id("doubleClickMessage");

    /** Right Click Message */
    public static final By RIGHT_CLICK_MESSAGE = By.id("rightClickMessage");

    /** Dynamic Click Message */
    public static final By DYNAMIC_CLICK_MESSAGE = By.id("dynamicClickMessage");

    // ─── Upload & Download Page ────────────────────────────────────────────────
    /** Upload and Download Heading */
    public static final By UPLOAD_DOWNLOAD_HEADING =
            By.xpath("//h1[contains(text(),'Upload and Download')]");

    /** Choose File Button */
    public static final By CHOOSE_FILE_BUTTON = By.id("uploadFile");

    /** Uploaded File Path Text */
    public static final By UPLOADED_FILE_PATH_TEXT = By.id("uploadedFilePath");

    /** Download Button */
    public static final By DOWNLOAD_BUTTON = By.id("downloadButton");

    // ─── Links Page ────────────────────────────────────────────────────────────
    /** Home Link */
    public static final By HOME_LINK =
            By.xpath("//a[@id='simpleLink' or (normalize-space(.)='Home' and not(contains(@id,'dynamic')))]");

    /** Empty Link (dynamic) */
    public static final By EMPTY_LINK = By.id("dynamicLink");

    /** Created Link → //*[@id="created"] */
    public static final By CREATED_LINK = By.id("created");

    /** Link Response */
    public static final By LINK_RESPONSE = By.id("linkResponse");

    /** Broken Links - Images Link */
    public static final By BROKEN_LINKS_IMAGES_LINK =
            By.xpath("//a[contains(text(),'Broken Links - Images')]");

    // ─── Dynamic Properties Page ───────────────────────────────────────────────
    /** Dynamic Properties Heading */
    public static final By DYNAMIC_PROPERTIES_HEADING =
            By.xpath("//div[@class='main-header' and contains(text(),'Dynamic Properties')]");

    /** Will Enable 5 Seconds Button */
    public static final By WILL_ENABLE_5_SEC_BUTTON = By.id("enableAfter");

    /** Color Change Button */
    public static final By COLOR_CHANGE_BUTTON =
            By.xpath("//button[contains(text(),'Color Change')]");

    /** Visible After 5 Seconds Button */
    public static final By VISIBLE_AFTER_5_SEC_BUTTON =
            By.xpath("//button[contains(text(),'Visible After 5 Seconds')]");

    // ─── Sidebar Menu Items ────────────────────────────────────────────────────
    /** Forms Menu */
    public static final By FORMS_MENU =
            By.xpath("//span[normalize-space(.)='Forms' and contains(@class,'group-header')]");

    /** Alerts, Frame & Windows Menu */
    public static final By ALERTS_FRAME_WINDOWS_MENU =
            By.xpath("//div[contains(text(),'Alerts, Frame & Windows')]");

    /** Widgets Menu */
    public static final By WIDGETS_MENU =
            By.xpath("//div[text()='Widgets']");

    /** Interactions Menu */
    public static final By INTERACTIONS_MENU =
            By.xpath("//div[contains(text(),'Interactions')]");

    /** Book Store Application Menu */
    public static final By BOOK_STORE_MENU =
            By.xpath("//div[contains(text(),'Book Store Application')]");

    // ─── Browser Windows Page ──────────────────────────────────────────────────
    /** Browser Windows Link */
    public static final By BROWSER_WINDOWS_LINK =
            By.xpath("//a[contains(text(),'Browser Windows')]");

    /** New Tab Button */
    public static final By NEW_TAB_BUTTON =
            By.xpath("//button[contains(text(),'New Tab')]");

    /** Sample Heading → //*[@id="sampleHeading"] */
    public static final By SAMPLE_HEADING = By.id("sampleHeading");

    /** New Window Button → //*[@id="windowButton"] */
    public static final By NEW_WINDOW_BUTTON = By.id("windowButton");

    /** This Is A Sample Page Heading */
    public static final By THIS_IS_SAMPLE_PAGE_HEADING =
            By.xpath("//h1[contains(text(),'This is a sample page')]");

    /** New Window Message Button → //button[@id="messageWindowButton"] */
    public static final By NEW_WINDOW_MESSAGE_BUTTON = By.id("messageWindowButton");

    /** Knowledge Increases By Text */
    public static final By KNOWLEDGE_INCREASES_TEXT =
            By.xpath("//*[contains(text(),'Knowledge increases by')]");

    /** Body */
    public static final By BODY = By.tagName("body");

    // ─── Alerts Page ──────────────────────────────────────────────────────────
    /** Alerts Link */
    public static final By ALERTS_LINK =
            By.xpath("//a[contains(text(),'Alerts') or contains(@aria-label,'Alerts')]");

    /** Alert Button → locator('#alertButton') */
    public static final By ALERT_BUTTON = By.id("alertButton");

    /** Timer Alert Button → locator('#timerAlertButton') */
    public static final By TIMER_ALERT_BUTTON = By.id("timerAlertButton");

    /** Prompt Button → locator('#promtButton') */
    public static final By PROMPT_BUTTON = By.id("promtButton");

    // ─── Frames Page ──────────────────────────────────────────────────────────
    /** Frames Link */
    public static final By FRAMES_LINK = By.xpath("//a[@href='/frames']");

    /** Frame 2 */
    public static final By FRAME_2 = By.id("frame2");

    /** Nested Frames Link */
    public static final By NESTED_FRAMES_LINK =
            By.xpath("//a[contains(text(),'Nested Frames')]");

    /** Page Heading (Nested Frames) → //*[@id="framesWrapper"]/h1 */
    public static final By NESTED_FRAMES_HEADING =
            By.xpath("//*[@id='framesWrapper']/h1");

    /** Frame 1 (parent) */
    public static final By FRAME_1 = By.id("frame1");

    /** Child Iframe Text */
    public static final By CHILD_IFRAME_TEXT =
            By.xpath("//body[contains(text(),'Child Iframe')]");

    /** Paragraph Text */
    public static final By PARAGRAPH_TEXT =
            By.xpath("//p[contains(text(),'Child Iframe')]");

    /** Frames Wrapper → //*[@id="framesWrapper"]/div[1] */
    public static final By FRAMES_WRAPPER = By.xpath("//*[@id='framesWrapper']/div[1]");

    // ─── Date Picker Page ──────────────────────────────────────────────────────
    /** Widgets Menu (sidebar) */
    public static final By WIDGETS_SIDEBAR =
            By.cssSelector("div:nth-child(4) > .group-header > .header-wrapper");

    /** Date Picker Link */
    public static final By DATE_PICKER_LINK =
            By.xpath("//a[contains(text(),'Date Picker')]");

    /** Date Picker Month Year Input → locator('#datePickerMonthYearInput') */
    public static final By DATE_PICKER_MONTH_YEAR_INPUT = By.id("datePickerMonthYearInput");

    /** Year Dropdown inside date picker */
    public static final By YEAR_DROPDOWN =
            By.xpath("//*[@id='datePickerMonthYear']/div[2]/div[2]/div/div/div/div/div[1]/div/div[2]/select");

    /** Date Picker Grid Cell - dynamic by aria-label pattern */
    public static final By DATE_PICKER_GRID_CELL_TEMPLATE =
            By.xpath("//div[@role='gridcell' and contains(@aria-label,'Choose')]");

    /** January 25th Date Cell */
    public static final By JAN_25TH_DATE_CELL =
            By.xpath("//div[@aria-label='Choose Thursday, January 25th, 2001']");

    /** Date And Time Picker Input */
    public static final By DATE_AND_TIME_PICKER_INPUT = By.id("dateAndTimePickerInput");

    /** June 2026 Header */
    public static final By JUNE_2026_HEADER =
            By.xpath("//button[contains(text(),'June') and contains(text(),'2026')]");

    /** June Button */
    public static final By JUNE_BUTTON =
            By.xpath("//button[normalize-space(.)='June']");

    /** August Button */
    public static final By AUGUST_BUTTON =
            By.xpath("//button[normalize-space(.)='August']");

    /** 2026 Year Button */
    public static final By YEAR_2026_BUTTON =
            By.xpath("//button[normalize-space(.)='2026']");

    /** 2031 Year Button */
    public static final By YEAR_2031_BUTTON =
            By.xpath("//button[normalize-space(.)='2031']");

    /** Friday August 1st Cell */
    public static final By FRIDAY_AUG_1ST_CELL =
            By.xpath("//div[@aria-label='Choose Friday, August 1st, 2031']");

    /** 01:00 Option */
    public static final By TIME_01_00_OPTION =
            By.xpath("//li[@aria-label='01:00'] | //div[normalize-space(.)='01:00']");

    // ─── Slider Page ──────────────────────────────────────────────────────────
    /** Slider Link */
    public static final By SLIDER_LINK =
            By.xpath("//a[contains(text(),'Slider')]");

    /** Slider → locator('#slider') input */
    public static final By SLIDER =
            By.xpath("//*[@id='sliderContainer']//input[@type='range']");

    /** Slider Value */
    public static final By SLIDER_VALUE =
            By.xpath("//*[@id='sliderContainer']/div[1]/span/div/div[1]");

    // ─── Tabs Page ─────────────────────────────────────────────────────────────
    /** Tabs Link */
    public static final By TABS_LINK =
            By.xpath("//a[contains(text(),'Tabs')]");

    /** Page Heading (Tabs) */
    public static final By TABS_HEADING =
            By.xpath("//*[@id='tabsContainer']/h1");

    /** What Tab Panel */
    public static final By WHAT_TAB_PANEL = By.id("demo-tabpane-what");

    /** Origin Tab */
    public static final By ORIGIN_TAB =
            By.xpath("//a[@id='demo-tab-origin' or contains(text(),'Origin')]");

    /** Origin Field */
    public static final By ORIGIN_FIELD = By.xpath("//*[@id='demo-tabpane-origin']/p[1]");

    /** Use Tab */
    public static final By USE_TAB =
            By.xpath("//a[@id='demo-tab-use' or contains(text(),'Use')]");

    /** Use Tab Panel */
    public static final By USE_TAB_PANEL = By.id("demo-tabpane-use");

    /** More Tab */
    public static final By MORE_TAB =
            By.xpath("//li[contains(text(),'More') or ./a[contains(text(),'More')]]");

    /** Paragraph */
    public static final By PARAGRAPH = By.xpath("//*[@id='demo-tabpane-use']/p");

    // ─── Droppable Page ────────────────────────────────────────────────────────
    /** Droppable Link */
    public static final By DROPPABLE_LINK =
            By.xpath("//a[contains(text(),'Droppable')]");

    /** Simple Tab Panel */
    public static final By SIMPLE_TAB_PANEL = By.id("droppableExample-tabpane-simple");
}
