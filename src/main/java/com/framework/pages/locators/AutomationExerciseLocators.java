package com.framework.pages.locators;

import org.openqa.selenium.By;

/**
 * AutomationExerciseLocators — all element locators for https://automationexercise.com
 * Sourced from the "Objects" sheet, TC_066 (User Authentication Flow — 122 steps, 7 pages).
 */
public final class AutomationExerciseLocators {

    private AutomationExerciseLocators() {}

    // ─── Home Page ─────────────────────────────────────────────────────────────
    /** AutomationExercise heading → //h1[contains(normalize-space(.),'AutomationExercise')] */
    public static final By HOME_HEADING =
            By.xpath("//h1[normalize-space(.)='AutomationExercise'] | //h1[contains(normalize-space(.),'AutomationExercise')]");

    /** Signup / Login link */
    public static final By SIGNUP_LOGIN_LINK =
            By.xpath("//a[contains(normalize-space(.),'Signup') and contains(@href,'/login')]");

    /** Logged In As (user) */
    public static final By LOGGED_IN_AS =
            By.xpath("//*[@id='header']//a[contains(.,'Logged in as')]");

    /** Products link in navigation */
    public static final By PRODUCTS_NAV_LINK =
            By.xpath("//*[@id='header']//a[contains(@href,'/products')]");

    /** Cart link in navigation */
    public static final By CART_NAV_LINK =
            By.xpath("//*[@id='header']//a[contains(@href,'/view_cart')]");

    /** Contact us link in navigation */
    public static final By CONTACT_US_NAV_LINK =
            By.xpath("//a[contains(normalize-space(.),'Contact us') or contains(@href,'/contact_us')]");

    /** Logout link */
    public static final By LOGOUT_LINK =
            By.xpath("//a[contains(normalize-space(.),'Logout') or contains(@href,'/logout')]");

    // ─── Signup / Login Page ───────────────────────────────────────────────────
    /** Name field in New User Signup → //input[@name='name'] */
    public static final By NAME_FIELD_NEW_SIGNUP = By.xpath("//input[@name='name']");

    /** Email Address field in New User Signup */
    public static final By EMAIL_FIELD_NEW_SIGNUP =
            By.xpath("//form[contains(.,'Signup')]//input[@name='email' or @placeholder='Email Address']");

    /** Signup button */
    public static final By SIGNUP_BUTTON =
            By.xpath("//button[normalize-space(.)='Signup' or contains(normalize-space(.),'Signup')]");

    // ─── Account Creation Page ─────────────────────────────────────────────────
    /** Mr. radio button → //*[@id="id_gender1"] */
    public static final By MR_RADIO_BUTTON = By.id("id_gender1");

    /** Password field → //*[@id="password"] */
    public static final By PASSWORD_FIELD = By.id("password");

    /** DOB Day dropdown → //*[@id="days"] */
    public static final By DOB_DAY_DROPDOWN = By.id("days");

    /** DOB Month dropdown → //*[@id="months"] */
    public static final By DOB_MONTH_DROPDOWN = By.id("months");

    /** DOB Year dropdown → //*[@id="years"] */
    public static final By DOB_YEAR_DROPDOWN = By.id("years");

    /** Newsletter checkbox → //*[@id="newsletter"] */
    public static final By NEWSLETTER_CHECKBOX = By.id("newsletter");

    /** Receive special offers checkbox → //*[@id="optin"] */
    public static final By SPECIAL_OFFERS_CHECKBOX = By.id("optin");

    /** First name field → //*[@id="first_name"] */
    public static final By FIRST_NAME_FIELD = By.id("first_name");

    /** Last name field → //*[@id="last_name"] */
    public static final By LAST_NAME_FIELD = By.id("last_name");

    /** Company field → //*[@id="company"] */
    public static final By COMPANY_FIELD = By.id("company");

    /** Address field → //*[@id="address1"] */
    public static final By ADDRESS_FIELD = By.id("address1");

    /** State field → //*[@id="state"] */
    public static final By STATE_FIELD = By.id("state");

    /** City field → //*[@id="city"] */
    public static final By CITY_FIELD = By.id("city");

    /** Zipcode field → locator('#zipcode') */
    public static final By ZIPCODE_FIELD = By.id("zipcode");

    /** Mobile number field → //*[@id="mobile_number"] */
    public static final By MOBILE_NUMBER_FIELD = By.id("mobile_number");

    /** Create Account button */
    public static final By CREATE_ACCOUNT_BUTTON =
            By.xpath("//button[normalize-space(.)='Create Account' or contains(normalize-space(.),'Create Account')]");

    /** Account Created heading */
    public static final By ACCOUNT_CREATED_HEADING =
            By.xpath("//*[@id='form']//h2[contains(normalize-space(.),'Account Created')]");

    /** Continue link */
    public static final By CONTINUE_LINK =
            By.xpath("//a[normalize-space(.)='Continue'] | //a[contains(normalize-space(.),'Continue')]");

    // ─── Products Page ─────────────────────────────────────────────────────────
    /** All Products heading */
    public static final By ALL_PRODUCTS_HEADING =
            By.xpath("//h2[contains(normalize-space(.),'All Products')]");

    /** Search Product field → //*[@id="search_product"] */
    public static final By SEARCH_PRODUCT_FIELD = By.id("search_product");

    /** Search submit button → //*[@id="submit_search"] */
    public static final By SEARCH_SUBMIT_BUTTON = By.id("submit_search");

    /** Searched Products heading */
    public static final By SEARCHED_PRODUCTS_HEADING =
            By.xpath("//h2[contains(normalize-space(.),'Searched Products')]");

    /** View Product link for first product */
    public static final By VIEW_PRODUCT_FIRST =
            By.xpath("(//a[contains(normalize-space(.),'View Product')])[1]");

    // ─── Product Detail Page ───────────────────────────────────────────────────
    /** Product Name */
    public static final By PRODUCT_NAME =
            By.xpath("//div[@class='product-information']//h2");

    /** Product Price */
    public static final By PRODUCT_PRICE =
            By.xpath("//div[@class='product-information']//span/span");

    /** Category info */
    public static final By CATEGORY_INFO =
            By.xpath("//div[@class='product-information']//p[1]");

    /** Brand info */
    public static final By BRAND_INFO =
            By.xpath("//div[@class='product-information']//p[4]");

    /** Availability info */
    public static final By AVAILABILITY_INFO =
            By.xpath("//div[@class='product-information']//p[2]");

    /** Quantity spinbutton → //*[@id="quantity"] */
    public static final By QUANTITY_SPINBUTTON = By.id("quantity");

    /** Add to cart button */
    public static final By ADD_TO_CART_BUTTON =
            By.xpath("//button[contains(normalize-space(.),'Add to cart') or contains(@class,'cart')]");

    /** Continue Shopping button */
    public static final By CONTINUE_SHOPPING_BUTTON =
            By.xpath("//button[normalize-space(.)='Continue Shopping']");

    /** Your Name field (review) → //*[@id="name"] */
    public static final By YOUR_NAME_REVIEW_FIELD = By.id("name");

    /** Email Address field (review) → //*[@id="email"] */
    public static final By EMAIL_ADDRESS_REVIEW_FIELD = By.id("email");

    /** Add Review Here textarea → //*[@id="review"] */
    public static final By ADD_REVIEW_TEXTAREA = By.id("review");

    /** Submit Review button → //*[@id="button-review"] */
    public static final By SUBMIT_REVIEW_BUTTON = By.id("button-review");

    // ─── Category / Brand Browsing ─────────────────────────────────────────────
    /** Women category link */
    public static final By WOMEN_CATEGORY_LINK =
            By.xpath("//*[@id='accordian']//a[contains(.,' Women')]");

    /** Women Dress sub-category */
    public static final By WOMEN_DRESS_LINK =
            By.xpath("//*[@id='Women']//a[contains(normalize-space(.),'Dress')]");

    /** Women Dress Products heading */
    public static final By WOMEN_DRESS_PRODUCTS_HEADING =
            By.xpath("//h2[contains(normalize-space(.),'Women - Dress')]");

    /** Men category link */
    public static final By MEN_CATEGORY_LINK =
            By.xpath("//*[@id='accordian']//a[contains(.,' Men')]");

    /** Men Tshirts sub-category */
    public static final By MEN_TSHIRTS_LINK =
            By.xpath("//*[@id='Men']//a[contains(normalize-space(.),'Tshirts')]");

    /** Kids category link */
    public static final By KIDS_CATEGORY_LINK =
            By.xpath("//a[@href='#Kids']");

    /** Kids Dress sub-category */
    public static final By KIDS_DRESS_LINK =
            By.xpath("//*[@id='Kids']//a[contains(normalize-space(.),'Dress')]");

    /** Kids Dress Products heading */
    public static final By KIDS_DRESS_PRODUCTS_HEADING =
            By.xpath("//h2[contains(normalize-space(.),'Kids - Dress')]");

    /** Polo brand link */
    public static final By POLO_BRAND_LINK =
            By.xpath("//a[contains(normalize-space(.),'Polo')]");

    /** Brand Polo Products heading */
    public static final By BRAND_POLO_HEADING =
            By.xpath("//h2[contains(normalize-space(.),'Brand - Polo')]");

    /** H&M brand link */
    public static final By HM_BRAND_LINK =
            By.xpath("//a[contains(normalize-space(.),'H&M')]");

    /** Brand H&M Products heading */
    public static final By BRAND_HM_HEADING =
            By.xpath("//h2[contains(normalize-space(.),'Brand - H&M')]");

    // ─── Footer Subscription ──────────────────────────────────────────────────
    /** Subscription email field → //*[@id="susbscribe_email"] */
    public static final By SUBSCRIPTION_EMAIL_FIELD = By.id("susbscribe_email");

    /** Subscribe button → //*[@id="subscribe"] */
    public static final By SUBSCRIBE_BUTTON = By.id("subscribe");

    // ─── Cart Page ─────────────────────────────────────────────────────────────
    /** Blue Top row → //*[@id="product-1"] */
    public static final By BLUE_TOP_ROW = By.id("product-1");

    /** Sleeveless Dress row → //*[@id="product-3"] */
    public static final By SLEEVELESS_DRESS_ROW = By.id("product-3");

    /** Cart Total cell */
    public static final By CART_TOTAL =
            By.xpath("//*[@id='product-3']/td[5]");

    /** Quantity button for product-1 */
    public static final By QTY_BTN_PRODUCT_1 =
            By.xpath("//*[@id='product-1']/td[4]/button");

    /** Quantity button for product-3 */
    public static final By QTY_BTN_PRODUCT_3 =
            By.xpath("//*[@id='product-3']/td[4]/button");

    /** Blue Top product link */
    public static final By BLUE_TOP_PRODUCT_LINK =
            By.xpath("//*[@id='product-1']/td[2]/h4/a");

    /** Proceed To Checkout button */
    public static final By PROCEED_TO_CHECKOUT_BUTTON =
            By.xpath("//a[contains(normalize-space(.),'Proceed To Checkout')]");

    // ─── Checkout Page ─────────────────────────────────────────────────────────
    /** Your Delivery Address heading */
    public static final By YOUR_DELIVERY_ADDRESS =
            By.xpath("//*[@id='address_delivery']/li[1]/h3");

    /** Your Billing Address heading */
    public static final By YOUR_BILLING_ADDRESS =
            By.xpath("//*[@id='address_invoice']/li[1]/h3");

    /** Review Your Order heading */
    public static final By REVIEW_YOUR_ORDER =
            By.xpath("//h2[contains(normalize-space(.),'Review Your Order')]");

    /** Rs. 2000 total row */
    public static final By TOTAL_RS_2000 =
            By.xpath("//*[@id='cart_info']//tr[contains(normalize-space(.),'Total Amount')]");

    /** Order comment textbox */
    public static final By ORDER_COMMENT_TEXTBOX =
            By.xpath("//*[@id='ordermsg']/textarea | //textarea[@name='message']");

    /** Place Order button */
    public static final By PLACE_ORDER_BUTTON =
            By.xpath("//a[normalize-space(.)='Place Order' or contains(normalize-space(.),'Place Order')]");

    // ─── Payment Page ──────────────────────────────────────────────────────────
    /** Name on Card field */
    public static final By NAME_ON_CARD_FIELD =
            By.xpath("//input[@name='name_on_card']");

    /** Card Number field */
    public static final By CARD_NUMBER_FIELD =
            By.xpath("//input[@name='card_number']");

    /** CVC field */
    public static final By CVC_FIELD =
            By.xpath("//input[@name='cvc']");

    /** Expiration Month field */
    public static final By EXPIRATION_MONTH_FIELD =
            By.xpath("//input[@name='expiry_month']");

    /** Expiration Year field */
    public static final By EXPIRATION_YEAR_FIELD =
            By.xpath("//input[@name='expiry_year']");

    /** Pay and Confirm Order button */
    public static final By PAY_AND_CONFIRM_BUTTON =
            By.xpath("//button[contains(normalize-space(.),'Pay and Confirm')]");

    /** Order Placed heading */
    public static final By ORDER_PLACED_HEADING =
            By.xpath("//h2[contains(normalize-space(.),'Order Placed')]");

    /** Order ID */
    public static final By ORDER_ID =
            By.xpath("//section//p[contains(.,'Order ID')]");

    /** Congratulations message */
    public static final By CONGRATULATIONS_MESSAGE =
            By.xpath("//p[contains(normalize-space(.),'Congratulations')]");

    /** Download Invoice link */
    public static final By DOWNLOAD_INVOICE_LINK =
            By.xpath("//a[contains(normalize-space(.),'Download Invoice')]");

    // ─── Contact Us Page ───────────────────────────────────────────────────────
    /** Name field */
    public static final By NAME_FIELD_CONTACT = By.id("name");

    /** Email field */
    public static final By EMAIL_FIELD_CONTACT = By.id("email");

    /** Subject field */
    public static final By SUBJECT_FIELD = By.id("subject");

    /** Message field */
    public static final By MESSAGE_FIELD = By.id("message");

    /** Submit button */
    public static final By SUBMIT_BUTTON =
            By.xpath("//input[@value='Submit']");

    /** Success message */
    public static final By SUCCESS_MESSAGE =
            By.xpath("//div[@class='status alert alert-success']");

    // ─── Login Page ────────────────────────────────────────────────────────────
    /** Login To Your Account heading */
    public static final By LOGIN_TO_YOUR_ACCOUNT =
            By.xpath("//h2[contains(normalize-space(.),'Login to your account')]");
}
