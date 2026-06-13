package com.framework.pages.locators;

import org.openqa.selenium.By;

/**
 * GlobalSQALocators — all element locators for
 * https://www.globalsqa.com/angularJs-protractor/BankingProject/
 * Sourced from the "Objects" sheet, TC_065 (Customer Login / Logout).
 */
public final class GlobalSQALocators {

    private GlobalSQALocators() {}

    // ─── Home / Login Page ─────────────────────────────────────────────────────
    /**
     * Customer Login Button
     * playwright: getByRole('button', { name: 'Customer Login' })
     * xpath: //body/div/div/div[2]/div/div[1]/div[1]/button
     */
    public static final By CUSTOMER_LOGIN_BUTTON =
            By.xpath("//button[normalize-space(.)='Customer Login'] | //button[contains(normalize-space(.),'Customer Login')]");

    /**
     * Your Name Dropdown (customer select)
     * playwright: locator('#userSelect')
     * xpath: //*[@id="userSelect"]
     */
    public static final By YOUR_NAME_DROPDOWN = By.id("userSelect");

    /**
     * Login Button (after selecting name)
     * playwright: getByRole('button', { name: 'Login' })
     * xpath: //body/div/div/div[2]/div/form/button
     */
    public static final By LOGIN_BUTTON =
            By.xpath("//button[normalize-space(.)='Login'] | //button[contains(normalize-space(.),'Login')]");

    // ─── Account Page ──────────────────────────────────────────────────────────
    /**
     * Welcome Message
     * playwright: getByText('Welcome Hermoine Granger !!')
     * xpath: //body/div/div/div[2]/div/div[1]/strong
     */
    public static final By WELCOME_MESSAGE =
            By.xpath("//strong[contains(normalize-space(.),'Welcome')]");

    // ─── Logout ────────────────────────────────────────────────────────────────
    /**
     * Logout Button
     * playwright: getByRole('button', { name: 'Logout' })
     * xpath: //body/div/div/div[1]/button[2]
     */
    public static final By LOGOUT_BUTTON =
            By.xpath("//button[normalize-space(.)='Logout'] | //button[contains(normalize-space(.),'Logout')]");
}
