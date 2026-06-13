package com.framework.testdata;

import com.framework.constants.FrameworkConstants;
import com.framework.utils.ExcelUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Collections;
import java.util.Map;

/**
 * TestDataProvider — resolves test data for each test case from the Excel file.
 * Provides strongly-typed data beans for each TC.
 *
 * Maps to the "Test Data" sheet in walnut-test-cases-selected-2026-06-12.xlsx
 * (copied to testdata/TestData.xlsx in the project).
 */
public final class TestDataProvider {

    private static final Logger log = LogManager.getLogger(TestDataProvider.class);
    private static final String FILE = FrameworkConstants.TESTDATA_FILE_PATH;
    private static final String SHEET = FrameworkConstants.SHEET_TESTDATA;

    private TestDataProvider() {}

    // ─── TC_067: DemoQA 138 ───────────────────────────────────────────────────

    public static DemoQATestData getDemoQATestData() {
        Map<String, String> row = ExcelUtils.getTestDataByDatasetName(FILE, SHEET, "Test Data - TC_067");
        if (row.isEmpty()) {
            log.warn("No test data found for TC_067 — using defaults");
            return DemoQATestData.defaults();
        }
        return DemoQATestData.from(row);
    }

    // ─── TC_065: GlobalSQA ────────────────────────────────────────────────────

    public static GlobalSQATestData getGlobalSQATestData() {
        Map<String, String> row = ExcelUtils.getTestDataByDatasetName(FILE, SHEET, "Test Data - TC_032");
        if (row.isEmpty()) {
            log.warn("No test data found for TC_065 — using defaults");
            return GlobalSQATestData.defaults();
        }
        return GlobalSQATestData.from(row);
    }

    // ─── TC_068: OrangeHRM ────────────────────────────────────────────────────

    public static OrangeHRMTestData getOrangeHRMTestData() {
        Map<String, String> row = ExcelUtils.getTestDataByDatasetName(FILE, SHEET, "Test Data - TC_068");
        if (row.isEmpty()) {
            log.warn("No test data found for TC_068 — using defaults");
            return OrangeHRMTestData.defaults();
        }
        return OrangeHRMTestData.from(row);
    }

    // ─── TC_066: AutomationExercise ───────────────────────────────────────────

    public static AutomationExerciseTestData getAutomationExerciseTestData() {
        Map<String, String> row = ExcelUtils.getTestDataByDatasetName(FILE, SHEET, "Test Data - TC_098");
        if (row.isEmpty()) {
            log.warn("No test data found for TC_066 — using defaults");
            return AutomationExerciseTestData.defaults();
        }
        return AutomationExerciseTestData.from(row);
    }

    // ─── TC_002: BlazDemo ─────────────────────────────────────────────────────

    public static BlazeDemoTestData getBlazeDemoTestData() {
        Map<String, String> row = ExcelUtils.getTestDataByDatasetName(FILE, SHEET, "Test Data - TC_036");
        if (row.isEmpty()) {
            log.warn("No test data found for TC_002 — using defaults");
            return BlazeDemoTestData.defaults();
        }
        return BlazeDemoTestData.from(row);
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Inner data classes (immutable value objects, one per test case)
    // ──────────────────────────────────────────────────────────────────────────

    /** Test data bean for TC_067 (DemoQA) */
    public static class DemoQATestData {
        public final String url;
        public final String expectedText;
        public final String fullName;
        public final String email;
        public final String currentAddress;
        public final String permanentAddress;
        public final String expectedText2;
        public final String expectedText3;
        public final String firstName;
        public final String lastName;
        public final String email2;
        public final String age;
        public final String salary;
        public final String department;
        public final String email3;
        public final String expectedText4;
        public final String expectedText5;
        public final String expectedText6;
        public final String expectedText7;
        public final String expectedText8;
        public final String expectedText9;
        public final String expectedText10;
        public final String expectedText11;
        public final String expectedText12;
        public final String expectedText13;
        public final String expectedText14;
        public final String date;
        public final String year;
        public final String sliderValue;
        public final String expectedText15;
        public final String expectedText16;
        public final String expectedText17;
        public final String expectedText18;
        public final String expectedText19;
        public final String state;
        public final String tabIndex;
        public final String tabIndex2;

        private DemoQATestData(Map<String, String> m) {
            this.url             = m.getOrDefault("url", "https://demoqa.com");
            this.expectedText    = m.getOrDefault("expected_text", "Text Box");
            this.fullName        = m.getOrDefault("full_name", "Ganesh");
            this.email           = m.getOrDefault("email", "abc@gmail.com");
            this.currentAddress  = m.getOrDefault("current_address", "banglore");
            this.permanentAddress= m.getOrDefault("permanent_address", "india");
            this.expectedText2   = m.getOrDefault("expected_text_2", "Name:Ganesh");
            this.expectedText3   = m.getOrDefault("expected_text_3", "You have selected :desktopdownloadsnotescommandswordFileexcelFile");
            this.firstName       = m.getOrDefault("first_name", "gana");
            this.lastName        = m.getOrDefault("last_name", "reddy");
            this.email2          = m.getOrDefault("email_2", "ab@faas");
            this.age             = m.getOrDefault("age", "21");
            this.salary          = m.getOrDefault("salary", "23000");
            this.department      = m.getOrDefault("department", "QA");
            this.email3          = m.getOrDefault("email_3", "ab@gmail.com");
            this.expectedText4   = m.getOrDefault("expected_text_4", "You have done a double click");
            this.expectedText5   = m.getOrDefault("expected_text_5", "You have done a right click");
            this.expectedText6   = m.getOrDefault("expected_text_6", "You have done a dynamic click");
            this.expectedText7   = m.getOrDefault("expected_text_7", "Links");
            this.expectedText8   = m.getOrDefault("expected_text_8", "Link has responded with staus 201 and status text Created");
            this.expectedText9   = m.getOrDefault("expected_text_9", "Broken Links - Images");
            this.expectedText10  = m.getOrDefault("expected_text_10", "This is a sample page");
            this.expectedText11  = m.getOrDefault("expected_text_11", "Knowledge increases by sharing");
            this.expectedText12  = m.getOrDefault("expected_text_12", "Nested Frames");
            this.expectedText13  = m.getOrDefault("expected_text_13", "Child Iframe");
            this.expectedText14  = m.getOrDefault("expected_text_14", "Sample Nested Iframe page");
            this.date            = m.getOrDefault("date", "0");
            this.year            = m.getOrDefault("year", "2001");
            this.sliderValue     = m.getOrDefault("slider_value", "76");
            this.expectedText15  = m.getOrDefault("expected_text_15", "Tabs");
            this.expectedText16  = m.getOrDefault("expected_text_16", "Contrary to popular belief");
            this.expectedText17  = m.getOrDefault("expected_text_17", "Use");
            this.expectedText18  = m.getOrDefault("expected_text_18", "It is a long established fact");
            this.expectedText19  = m.getOrDefault("expected_text_19", "Book Store Application");
            this.state           = m.getOrDefault("state", "disabled");
            this.tabIndex        = m.getOrDefault("tab_index", "1");
            this.tabIndex2       = m.getOrDefault("tab_index2", "1");
        }

        public static DemoQATestData from(Map<String, String> m) { return new DemoQATestData(m); }
        public static DemoQATestData defaults() { return new DemoQATestData(Collections.emptyMap()); }
    }

    /** Test data bean for TC_065 (GlobalSQA) */
    public static class GlobalSQATestData {
        public final String url;
        public final String username;
        public final String welcomeMessage;

        private GlobalSQATestData(Map<String, String> m) {
            this.url            = m.getOrDefault("url", "https://www.globalsqa.com/angularJs-protractor/BankingProject/#/login");
            this.username       = m.getOrDefault("username", "Hermoine Granger");
            this.welcomeMessage = m.getOrDefault("welcome_message", "Welcome Hermoine Granger !!");
        }

        public static GlobalSQATestData from(Map<String, String> m) { return new GlobalSQATestData(m); }
        public static GlobalSQATestData defaults() { return new GlobalSQATestData(Collections.emptyMap()); }
    }

    /** Test data bean for TC_068 (OrangeHRM) */
    public static class OrangeHRMTestData {
        public final String url;
        public final String invalidUsername;
        public final String invalidPassword;
        public final String expectedState;
        public final int    loopCount;
        public final int    maxCount;
        public final String validUsername;
        public final String validPassword;
        public final String expectedState2;

        private OrangeHRMTestData(Map<String, String> m) {
            this.url             = m.getOrDefault("url", "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
            this.invalidUsername = m.getOrDefault("invalid_username", "invalid_user");
            this.invalidPassword = m.getOrDefault("invalid_password", "invalid_pass");
            this.expectedState   = m.getOrDefault("expected_state", "Invalid credentials");
            this.loopCount       = Integer.parseInt(m.getOrDefault("loop_count", "0"));
            this.maxCount        = Integer.parseInt(m.getOrDefault("max_count", "5"));
            this.validUsername   = m.getOrDefault("valid_username", "Admin");
            this.validPassword   = m.getOrDefault("valid_password", "admin123");
            this.expectedState2  = m.getOrDefault("expected_state_2", "visible");
        }

        public static OrangeHRMTestData from(Map<String, String> m) { return new OrangeHRMTestData(m); }
        public static OrangeHRMTestData defaults() { return new OrangeHRMTestData(Collections.emptyMap()); }
    }

    /** Test data bean for TC_066 (AutomationExercise) */
    public static class AutomationExerciseTestData {
        public final String url;
        public final String signupName;
        public final String signupEmail;
        public final String password;
        public final String dobDay;
        public final String dobMonth;
        public final String dobYear;
        public final String firstName;
        public final String lastName;
        public final String company;
        public final String address;
        public final String state;
        public final String city;
        public final String zipcode;
        public final String mobileNumber;
        public final String searchProduct;
        public final String quantity;
        public final String searchProduct2;
        public final String reviewName;
        public final String reviewEmail;
        public final String reviewText;
        public final String subscriptionEmail;
        public final String orderComment;
        public final String nameOnCard;
        public final String cardNumber;
        public final String cvc;
        public final String expirationMonth;
        public final String expirationYear;
        public final String contactName;
        public final String contactEmail;
        public final String contactSubject;
        public final String contactMessage;

        private AutomationExerciseTestData(Map<String, String> m) {
            this.url              = m.getOrDefault("url", "https://automationexercise.com");
            this.signupName       = m.getOrDefault("name_field_in_new_user_signup", "Thiruvenkatam Ramasamy Pillai");
            this.signupEmail      = m.getOrDefault("email_address_field_in_new_user_signup", "priya.venkataraman84@rediffmail.com");
            this.password         = m.getOrDefault("password_field", "Test@12345");
            this.dobDay           = m.getOrDefault("dob_day_dropdown", "15");
            this.dobMonth         = m.getOrDefault("dob_month_dropdown", "May");
            this.dobYear          = m.getOrDefault("dob_year_dropdown", "1998");
            this.firstName        = m.getOrDefault("first_name_field", "Ganesh");
            this.lastName         = m.getOrDefault("last_name_field", "Kumar");
            this.company          = m.getOrDefault("company_field", "TestCompany");
            this.address          = m.getOrDefault("address_field", "123 MG Road");
            this.state            = m.getOrDefault("state_field", "Karnataka");
            this.city             = m.getOrDefault("city_field", "Bangalore");
            this.zipcode          = m.getOrDefault("zipcode_field", "560066");
            this.mobileNumber     = m.getOrDefault("mobile_number_field", "9876543210");
            this.searchProduct    = m.getOrDefault("search_product_field", "Top");
            this.quantity         = m.getOrDefault("quantity_spinbutton", "2");
            this.searchProduct2   = m.getOrDefault("search_product_field_2", "Dress");
            this.reviewName       = m.getOrDefault("your_name_field", "Ganesh Kumar");
            this.reviewEmail      = m.getOrDefault("email_address_field", "ganesh_1780921200846@mailinator.com");
            this.reviewText       = m.getOrDefault("add_review_here_textarea", "Product quality is very good");
            this.subscriptionEmail= m.getOrDefault("subscription_email_field_in_footer", "ganesh_1780921200846@mailinator.com");
            this.orderComment     = m.getOrDefault("order_comment_textbox", "Automation E2E Order Validation");
            this.nameOnCard       = m.getOrDefault("name_on_card_field", "Ganesh Kumar");
            this.cardNumber       = m.getOrDefault("card_number_field", "4111111111111111");
            this.cvc              = m.getOrDefault("cvc_field", "123");
            this.expirationMonth  = m.getOrDefault("expiration_month_field", "12");
            this.expirationYear   = m.getOrDefault("expiration_year_field", "2030");
            this.contactName      = m.getOrDefault("name_field", "Ganesh Kumar");
            this.contactEmail     = m.getOrDefault("email_field", "ganesh_1780921200846@mailinator.com");
            this.contactSubject   = m.getOrDefault("subject_field", "Automation Testing Query");
            this.contactMessage   = m.getOrDefault("message_field", "This is an automated test message");
        }

        public static AutomationExerciseTestData from(Map<String, String> m) { return new AutomationExerciseTestData(m); }
        public static AutomationExerciseTestData defaults() { return new AutomationExerciseTestData(Collections.emptyMap()); }
    }

    /** Test data bean for TC_002 (BlazDemo) */
    public static class BlazeDemoTestData {
        public final String url;
        public final String departureCity;
        public final String destinationCity;
        public final String name;
        public final String address;
        public final String city;
        public final String state;
        public final String zipCode;
        public final String creditCardNumber;
        public final String confirmationMessage;

        private BlazeDemoTestData(Map<String, String> m) {
            this.url                = m.getOrDefault("url", "http://blazedemo.com");
            this.departureCity      = m.getOrDefault("departure_city", "Boston");
            this.destinationCity    = m.getOrDefault("destination_city", "London");
            this.name               = m.getOrDefault("inputname", "Test User");
            this.address            = m.getOrDefault("address", "123 Test St");
            this.city               = m.getOrDefault("city", "Boston");
            this.state              = m.getOrDefault("state", "MA");
            this.zipCode            = m.getOrDefault("zip_code", "02101");
            this.creditCardNumber   = m.getOrDefault("credit_card_number", "4111111111111111");
            this.confirmationMessage= m.getOrDefault("confirmation_message", "Thank you for your purchase");
        }

        public static BlazeDemoTestData from(Map<String, String> m) { return new BlazeDemoTestData(m); }
        public static BlazeDemoTestData defaults() { return new BlazeDemoTestData(Collections.emptyMap()); }
    }
}
