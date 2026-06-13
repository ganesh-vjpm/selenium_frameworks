package com.framework.pages.actions;

import com.framework.base.BasePage;
import com.framework.pages.locators.AutomationExerciseLocators;
import com.framework.reports.ExtentManager;
import com.framework.utils.AssertUtils;

/**
 * AutomationExerciseActions — action methods for https://automationexercise.com
 * Maps to TC_066: User Authentication Flow (122 steps across 7 pages).
 */
public class AutomationExerciseActions extends BasePage {

    // ─── Navigation ───────────────────────────────────────────────────────────

    public AutomationExerciseActions navigateToSite(String url) {
        navigateTo(url);
        ExtentManager.info("Navigated to AutomationExercise: " + url);
        return this;
    }

    // ─── Home Page ─────────────────────────────────────────────────────────────

    public AutomationExerciseActions verifyHomePageLoaded() {
        AssertUtils.assertTrue(isDisplayed(AutomationExerciseLocators.HOME_HEADING),
                "AutomationExercise home heading should be visible");
        ExtentManager.pass("Home page loaded — heading visible");
        return this;
    }

    public AutomationExerciseActions clickSignupLoginLink() {
        click(AutomationExerciseLocators.SIGNUP_LOGIN_LINK);
        ExtentManager.info("Clicked Signup / Login link");
        return this;
    }

    public AutomationExerciseActions verifyLoggedInAs(String username) {
        String actual = getText(AutomationExerciseLocators.LOGGED_IN_AS);
        AssertUtils.assertContains(actual, username, "Logged in as: " + username);
        ExtentManager.pass("Logged in as: " + actual);
        return this;
    }

    // ─── Signup ────────────────────────────────────────────────────────────────

    public AutomationExerciseActions enterNameInNewUserSignup(String name) {
        type(AutomationExerciseLocators.NAME_FIELD_NEW_SIGNUP, name);
        ExtentManager.info("Entered name in New User Signup: " + name);
        return this;
    }

    public AutomationExerciseActions enterEmailInNewUserSignup(String email) {
        type(AutomationExerciseLocators.EMAIL_FIELD_NEW_SIGNUP, email);
        ExtentManager.info("Entered email in New User Signup: " + email);
        return this;
    }

    public AutomationExerciseActions clickSignupButton() {
        click(AutomationExerciseLocators.SIGNUP_BUTTON);
        ExtentManager.info("Clicked Signup button");
        return this;
    }

    // ─── Account Creation ──────────────────────────────────────────────────────

    public AutomationExerciseActions clickMrRadioButton() {
        jsClick(AutomationExerciseLocators.MR_RADIO_BUTTON);
        ExtentManager.info("Clicked Mr. radio button");
        return this;
    }

    public AutomationExerciseActions enterPassword(String password) {
        type(AutomationExerciseLocators.PASSWORD_FIELD, password);
        ExtentManager.info("Entered password");
        return this;
    }

    public AutomationExerciseActions selectDobDay(String day) {
        selectByVisibleText(AutomationExerciseLocators.DOB_DAY_DROPDOWN, day);
        ExtentManager.info("Selected DOB day: " + day);
        return this;
    }

    public AutomationExerciseActions selectDobMonth(String month) {
        selectByVisibleText(AutomationExerciseLocators.DOB_MONTH_DROPDOWN, month);
        ExtentManager.info("Selected DOB month: " + month);
        return this;
    }

    public AutomationExerciseActions selectDobYear(String year) {
        selectByVisibleText(AutomationExerciseLocators.DOB_YEAR_DROPDOWN, year);
        ExtentManager.info("Selected DOB year: " + year);
        return this;
    }

    public AutomationExerciseActions clickNewsletterCheckbox() {
        jsClick(AutomationExerciseLocators.NEWSLETTER_CHECKBOX);
        ExtentManager.info("Clicked Newsletter checkbox");
        return this;
    }

    public AutomationExerciseActions clickSpecialOffersCheckbox() {
        jsClick(AutomationExerciseLocators.SPECIAL_OFFERS_CHECKBOX);
        ExtentManager.info("Clicked Receive special offers checkbox");
        return this;
    }

    public AutomationExerciseActions enterFirstName(String firstName) {
        type(AutomationExerciseLocators.FIRST_NAME_FIELD, firstName);
        ExtentManager.info("Entered first name: " + firstName);
        return this;
    }

    public AutomationExerciseActions enterLastName(String lastName) {
        type(AutomationExerciseLocators.LAST_NAME_FIELD, lastName);
        ExtentManager.info("Entered last name: " + lastName);
        return this;
    }

    public AutomationExerciseActions enterCompany(String company) {
        type(AutomationExerciseLocators.COMPANY_FIELD, company);
        ExtentManager.info("Entered company: " + company);
        return this;
    }

    public AutomationExerciseActions enterAddress(String address) {
        type(AutomationExerciseLocators.ADDRESS_FIELD, address);
        ExtentManager.info("Entered address: " + address);
        return this;
    }

    public AutomationExerciseActions enterState(String state) {
        type(AutomationExerciseLocators.STATE_FIELD, state);
        ExtentManager.info("Entered state: " + state);
        return this;
    }

    public AutomationExerciseActions enterCity(String city) {
        type(AutomationExerciseLocators.CITY_FIELD, city);
        ExtentManager.info("Entered city: " + city);
        return this;
    }

    public AutomationExerciseActions enterZipcode(String zipcode) {
        type(AutomationExerciseLocators.ZIPCODE_FIELD, zipcode);
        ExtentManager.info("Entered zipcode: " + zipcode);
        return this;
    }

    public AutomationExerciseActions enterMobileNumber(String mobile) {
        type(AutomationExerciseLocators.MOBILE_NUMBER_FIELD, mobile);
        ExtentManager.info("Entered mobile number: " + mobile);
        return this;
    }

    public AutomationExerciseActions clickCreateAccountButton() {
        click(AutomationExerciseLocators.CREATE_ACCOUNT_BUTTON);
        ExtentManager.info("Clicked Create Account button");
        return this;
    }

    public AutomationExerciseActions verifyAccountCreated() {
        AssertUtils.assertTrue(isDisplayed(AutomationExerciseLocators.ACCOUNT_CREATED_HEADING),
                "Account Created heading should be visible");
        ExtentManager.pass("Account Created! heading is visible");
        return this;
    }

    public AutomationExerciseActions clickContinueLink() {
        click(AutomationExerciseLocators.CONTINUE_LINK);
        ExtentManager.info("Clicked Continue link");
        return this;
    }

    // ─── Products ──────────────────────────────────────────────────────────────

    public AutomationExerciseActions clickProductsNavLink() {
        click(AutomationExerciseLocators.PRODUCTS_NAV_LINK);
        ExtentManager.info("Clicked Products nav link");
        return this;
    }

    public AutomationExerciseActions verifyAllProductsHeading() {
        AssertUtils.assertTrue(isDisplayed(AutomationExerciseLocators.ALL_PRODUCTS_HEADING),
                "All Products heading should be visible");
        ExtentManager.pass("All Products heading is visible");
        return this;
    }

    public AutomationExerciseActions searchProduct(String productName) {
        type(AutomationExerciseLocators.SEARCH_PRODUCT_FIELD, productName);
        click(AutomationExerciseLocators.SEARCH_SUBMIT_BUTTON);
        ExtentManager.info("Searched for product: " + productName);
        return this;
    }

    public AutomationExerciseActions verifySearchedProductsHeading() {
        AssertUtils.assertTrue(isDisplayed(AutomationExerciseLocators.SEARCHED_PRODUCTS_HEADING),
                "Searched Products heading should be visible");
        ExtentManager.pass("Searched Products heading is visible");
        return this;
    }

    public AutomationExerciseActions clickViewProductFirst() {
        click(AutomationExerciseLocators.VIEW_PRODUCT_FIRST);
        ExtentManager.info("Clicked View Product (first)");
        return this;
    }

    public String getProductName() {
        return getText(AutomationExerciseLocators.PRODUCT_NAME);
    }

    public String getProductPrice() {
        return getText(AutomationExerciseLocators.PRODUCT_PRICE);
    }

    public AutomationExerciseActions verifyCategory(String expected) {
        String actual = getText(AutomationExerciseLocators.CATEGORY_INFO);
        AssertUtils.assertContains(actual, expected, "Category should contain: " + expected);
        ExtentManager.pass("Category verified: " + actual);
        return this;
    }

    public AutomationExerciseActions enterQuantity(String quantity) {
        clearAndType(AutomationExerciseLocators.QUANTITY_SPINBUTTON, quantity);
        ExtentManager.info("Entered quantity: " + quantity);
        return this;
    }

    public AutomationExerciseActions clickAddToCart() {
        click(AutomationExerciseLocators.ADD_TO_CART_BUTTON);
        ExtentManager.info("Clicked Add to cart");
        return this;
    }

    public AutomationExerciseActions clickContinueShopping() {
        click(AutomationExerciseLocators.CONTINUE_SHOPPING_BUTTON);
        ExtentManager.info("Clicked Continue Shopping");
        return this;
    }

    // ─── Review ────────────────────────────────────────────────────────────────

    public AutomationExerciseActions enterReviewName(String name) {
        type(AutomationExerciseLocators.YOUR_NAME_REVIEW_FIELD, name);
        ExtentManager.info("Entered review name: " + name);
        return this;
    }

    public AutomationExerciseActions enterReviewEmail(String email) {
        type(AutomationExerciseLocators.EMAIL_ADDRESS_REVIEW_FIELD, email);
        ExtentManager.info("Entered review email: " + email);
        return this;
    }

    public AutomationExerciseActions enterReviewText(String review) {
        type(AutomationExerciseLocators.ADD_REVIEW_TEXTAREA, review);
        ExtentManager.info("Entered review: " + review);
        return this;
    }

    public AutomationExerciseActions clickSubmitReview() {
        click(AutomationExerciseLocators.SUBMIT_REVIEW_BUTTON);
        ExtentManager.info("Clicked Submit Review");
        return this;
    }

    // ─── Category Browsing ─────────────────────────────────────────────────────

    public AutomationExerciseActions clickWomenCategory() {
        click(AutomationExerciseLocators.WOMEN_CATEGORY_LINK);
        ExtentManager.info("Clicked Women category");
        return this;
    }

    public AutomationExerciseActions clickWomenDress() {
        click(AutomationExerciseLocators.WOMEN_DRESS_LINK);
        ExtentManager.info("Clicked Women Dress sub-category");
        return this;
    }

    public AutomationExerciseActions clickMenCategory() {
        click(AutomationExerciseLocators.MEN_CATEGORY_LINK);
        ExtentManager.info("Clicked Men category");
        return this;
    }

    public AutomationExerciseActions clickMenTshirts() {
        click(AutomationExerciseLocators.MEN_TSHIRTS_LINK);
        ExtentManager.info("Clicked Men Tshirts sub-category");
        return this;
    }

    public AutomationExerciseActions clickKidsCategory() {
        jsClick(AutomationExerciseLocators.KIDS_CATEGORY_LINK);
        ExtentManager.info("Clicked Kids category");
        return this;
    }

    public AutomationExerciseActions clickKidsDress() {
        click(AutomationExerciseLocators.KIDS_DRESS_LINK);
        ExtentManager.info("Clicked Kids Dress sub-category");
        return this;
    }

    public AutomationExerciseActions clickPoloBrand() {
        click(AutomationExerciseLocators.POLO_BRAND_LINK);
        ExtentManager.info("Clicked Polo brand");
        return this;
    }

    public AutomationExerciseActions clickHMBrand() {
        click(AutomationExerciseLocators.HM_BRAND_LINK);
        ExtentManager.info("Clicked H&M brand");
        return this;
    }

    // ─── Subscription ──────────────────────────────────────────────────────────

    public AutomationExerciseActions subscribeWithEmail(String email) {
        scrollToBottom();
        type(AutomationExerciseLocators.SUBSCRIPTION_EMAIL_FIELD, email);
        click(AutomationExerciseLocators.SUBSCRIBE_BUTTON);
        ExtentManager.info("Subscribed with email: " + email);
        return this;
    }

    // ─── Cart ──────────────────────────────────────────────────────────────────

    public AutomationExerciseActions clickCartNavLink() {
        click(AutomationExerciseLocators.CART_NAV_LINK);
        ExtentManager.info("Clicked Cart nav link");
        return this;
    }

    public AutomationExerciseActions verifyCartContainsProduct(String productName) {
        org.openqa.selenium.By locator = org.openqa.selenium.By.xpath(
                "//*[contains(normalize-space(.), '" + productName + "')]");
        AssertUtils.assertTrue(isDisplayed(locator), "Cart should contain: " + productName);
        ExtentManager.pass("Cart contains: " + productName);
        return this;
    }

    public String getCartTotal() {
        return getText(AutomationExerciseLocators.CART_TOTAL);
    }

    public AutomationExerciseActions clickProceedToCheckout() {
        click(AutomationExerciseLocators.PROCEED_TO_CHECKOUT_BUTTON);
        ExtentManager.info("Clicked Proceed To Checkout");
        return this;
    }

    // ─── Checkout ──────────────────────────────────────────────────────────────

    public AutomationExerciseActions enterOrderComment(String comment) {
        type(AutomationExerciseLocators.ORDER_COMMENT_TEXTBOX, comment);
        ExtentManager.info("Entered order comment: " + comment);
        return this;
    }

    public AutomationExerciseActions clickPlaceOrder() {
        click(AutomationExerciseLocators.PLACE_ORDER_BUTTON);
        ExtentManager.info("Clicked Place Order");
        return this;
    }

    // ─── Payment ───────────────────────────────────────────────────────────────

    public AutomationExerciseActions enterNameOnCard(String name) {
        type(AutomationExerciseLocators.NAME_ON_CARD_FIELD, name);
        return this;
    }

    public AutomationExerciseActions enterCardNumber(String number) {
        type(AutomationExerciseLocators.CARD_NUMBER_FIELD, number);
        return this;
    }

    public AutomationExerciseActions enterCvc(String cvc) {
        type(AutomationExerciseLocators.CVC_FIELD, cvc);
        return this;
    }

    public AutomationExerciseActions enterExpirationMonth(String month) {
        type(AutomationExerciseLocators.EXPIRATION_MONTH_FIELD, month);
        return this;
    }

    public AutomationExerciseActions enterExpirationYear(String year) {
        type(AutomationExerciseLocators.EXPIRATION_YEAR_FIELD, year);
        return this;
    }

    public AutomationExerciseActions clickPayAndConfirm() {
        click(AutomationExerciseLocators.PAY_AND_CONFIRM_BUTTON);
        ExtentManager.info("Clicked Pay and Confirm Order");
        return this;
    }

    public AutomationExerciseActions verifyOrderPlaced() {
        AssertUtils.assertTrue(isDisplayed(AutomationExerciseLocators.ORDER_PLACED_HEADING),
                "Order Placed heading should be visible");
        ExtentManager.pass("Order Placed! confirmed");
        return this;
    }

    public String getOrderId() {
        return getText(AutomationExerciseLocators.ORDER_ID);
    }

    public AutomationExerciseActions clickDownloadInvoice() {
        click(AutomationExerciseLocators.DOWNLOAD_INVOICE_LINK);
        ExtentManager.info("Clicked Download Invoice");
        return this;
    }

    // ─── Contact Us ────────────────────────────────────────────────────────────

    public AutomationExerciseActions clickContactUs() {
        click(AutomationExerciseLocators.CONTACT_US_NAV_LINK);
        ExtentManager.info("Clicked Contact us link");
        return this;
    }

    public AutomationExerciseActions fillContactForm(String name, String email, String subject, String message) {
        type(AutomationExerciseLocators.NAME_FIELD_CONTACT, name);
        type(AutomationExerciseLocators.EMAIL_FIELD_CONTACT, email);
        type(AutomationExerciseLocators.SUBJECT_FIELD, subject);
        type(AutomationExerciseLocators.MESSAGE_FIELD, message);
        ExtentManager.info("Filled contact form");
        return this;
    }

    public AutomationExerciseActions clickSubmitContact() {
        click(AutomationExerciseLocators.SUBMIT_BUTTON);
        try { acceptAlert(); } catch (Exception ignored) {}
        ExtentManager.info("Submitted contact form");
        return this;
    }

    public AutomationExerciseActions verifyContactSuccessMessage() {
        AssertUtils.assertTrue(isDisplayed(AutomationExerciseLocators.SUCCESS_MESSAGE),
                "Contact success message should be visible");
        ExtentManager.pass("Contact form submitted successfully");
        return this;
    }

    // ─── Logout ────────────────────────────────────────────────────────────────

    public AutomationExerciseActions clickLogout() {
        click(AutomationExerciseLocators.LOGOUT_LINK);
        ExtentManager.info("Clicked Logout");
        return this;
    }

    public AutomationExerciseActions verifyLoginPage() {
        AssertUtils.assertTrue(isDisplayed(AutomationExerciseLocators.LOGIN_TO_YOUR_ACCOUNT),
                "Login page should be displayed after logout");
        ExtentManager.pass("Login page displayed after logout");
        return this;
    }
}
