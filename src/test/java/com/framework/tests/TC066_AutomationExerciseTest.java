package com.framework.tests;

import com.framework.base.BaseTest;
import com.framework.listeners.RetryAnalyzer;
import com.framework.listeners.TestListener;
import com.framework.pages.actions.AutomationExerciseActions;
import com.framework.reports.ExtentManager;
import com.framework.testdata.TestDataProvider;
import com.framework.testdata.TestDataProvider.AutomationExerciseTestData;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

/**
 * TC_066 — User Authentication Flow on AutomationExercise
 * 122 steps across 7 pages.
 *
 * Covers:
 *  - User registration & signup
 *  - Product search & add to cart
 *  - Category/Brand browsing
 *  - Cart & checkout
 *  - Payment & order confirmation
 *  - Contact Us form
 *  - Logout
 */
@Listeners(TestListener.class)
public class TC066_AutomationExerciseTest extends BaseTest {

    @Test(
        description = "TC_066: User Authentication Flow — 122 steps across 7 pages",
        retryAnalyzer = RetryAnalyzer.class
    )
    public void tc066_UserAuthenticationFlow() {
        ExtentManager.assignCategory("AutomationExercise", "E2E", "Regression");
        ExtentManager.assignAuthor("ganesh");

        AutomationExerciseTestData data = TestDataProvider.getAutomationExerciseTestData();
        AutomationExerciseActions page = new AutomationExerciseActions();

        // ── Step 1: Navigate
        page.navigateToSite(data.url);

        // ── Step 2: Verify home page
        page.verifyHomePageLoaded();

        // ── Step 3: Click Signup/Login
        page.clickSignupLoginLink();

        // ── Steps 6-8: Enter signup details
        page.enterNameInNewUserSignup(data.signupName);
        page.enterEmailInNewUserSignup(data.signupEmail);
        page.clickSignupButton();

        // ── Steps 9-25: Fill account creation form
        page.clickMrRadioButton();
        page.enterPassword(data.password);
        page.selectDobDay(data.dobDay);
        page.selectDobMonth(data.dobMonth);
        page.selectDobYear(data.dobYear);
        page.clickNewsletterCheckbox();
        page.clickSpecialOffersCheckbox();
        page.enterFirstName(data.firstName);
        page.enterLastName(data.lastName);
        page.enterCompany(data.company);
        page.enterAddress(data.address);
        page.enterState(data.state);
        page.enterCity(data.city);
        page.enterZipcode(data.zipcode);
        page.enterMobileNumber(data.mobileNumber);

        // ── Step 26-29: Create account & continue
        page.clickCreateAccountButton();
        page.verifyAccountCreated();
        page.clickContinueLink();

        // ── Steps 30-34: Browse products
        page.clickProductsNavLink();
        page.verifyAllProductsHeading();
        page.searchProduct(data.searchProduct);
        page.verifySearchedProductsHeading();
        page.clickViewProductFirst();

        // ── Steps 36-43: Add first product
        String product1Name = page.getProductName();
        String product1Price = page.getProductPrice();
        ExtentManager.info("Product 1: " + product1Name + " @ " + product1Price);
        page.verifyCategory("Women > Tops");
        page.enterQuantity(data.quantity);
        page.clickAddToCart();
        page.clickContinueShopping();

        // ── Steps 44-52: Search and add second product
        page.clickProductsNavLink();
        page.searchProduct(data.searchProduct2);
        page.verifySearchedProductsHeading();
        page.clickViewProductFirst();
        String product2Name = page.getProductName();
        String product2Price = page.getProductPrice();
        ExtentManager.info("Product 2: " + product2Name + " @ " + product2Price);
        page.clickAddToCart();

        // ── Steps 53-59: View Cart
        page.clickCartNavLink();
        String cartTotal = page.getCartTotal();
        ExtentManager.info("Cart Total: " + cartTotal);

        // ── Step 63: Click product link for review
        page.clickProductsNavLink();
        page.searchProduct(data.searchProduct);
        page.clickViewProductFirst();

        // ── Steps 64-67: Submit review
        page.enterReviewName(data.reviewName);
        page.enterReviewEmail(data.reviewEmail);
        page.enterReviewText(data.reviewText);
        page.clickSubmitReview();

        // ── Steps 68-81: Category browsing
        page.clickWomenCategory();
        page.clickWomenDress();
        page.clickViewProductFirst();
        page.verifyCategory("Women > Dress");
        page.clickMenCategory();
        page.clickMenTshirts();
        page.clickViewProductFirst();
        page.verifyCategory("Men > Tshirts");
        page.clickKidsCategory();
        page.clickKidsDress();
        page.clickViewProductFirst();
        page.verifyCategory("Kids > Dress");

        // ── Steps 82-88: Brand browsing
        page.clickPoloBrand();
        page.clickHMBrand();
        page.clickViewProductFirst();

        // ── Steps 89-93: Subscription
        page.subscribeWithEmail(data.subscriptionEmail);
        page.clickCartNavLink();
        page.subscribeWithEmail(data.subscriptionEmail);

        // ── Steps 94-112: Checkout & Payment
        page.clickProceedToCheckout();
        page.enterOrderComment(data.orderComment);
        page.clickPlaceOrder();
        page.enterNameOnCard(data.nameOnCard);
        page.enterCardNumber(data.cardNumber);
        page.enterCvc(data.cvc);
        page.enterExpirationMonth(data.expirationMonth);
        page.enterExpirationYear(data.expirationYear);
        page.clickPayAndConfirm();
        page.verifyOrderPlaced();

        String orderId = page.getOrderId();
        ExtentManager.info("Order ID: " + orderId);

        page.clickDownloadInvoice();

        // ── Steps 113-119: Contact Us
        page.clickContactUs();
        page.fillContactForm(data.contactName, data.contactEmail, data.contactSubject, data.contactMessage);
        page.clickSubmitContact();
        page.verifyContactSuccessMessage();

        // ── Steps 120-121: Logout
        page.clickLogout();
        page.verifyLoginPage();

        ExtentManager.pass("TC_066 completed — Full E2E User Authentication Flow verified");
    }
}
