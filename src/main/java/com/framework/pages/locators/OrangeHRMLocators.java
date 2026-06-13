package com.framework.pages.locators;

import org.openqa.selenium.By;

/**
 * OrangeHRMLocators — all element locators for
 * https://opensource-demo.orangehrmlive.com/
 * Sourced from the "Objects" sheet, TC_068 (Login with IF / WHILE).
 */
public final class OrangeHRMLocators {

    private OrangeHRMLocators() {}

    // ─── Login Page ────────────────────────────────────────────────────────────
    /**
     * Username Field
     * playwright: getByRole('textbox', { name: 'Username' })
     * xpath: //input[@name='username']
     */
    public static final By USERNAME_FIELD = By.xpath("//input[@name='username']");

    /**
     * Password Field
     * playwright: getByRole('textbox', { name: 'Password' })
     * xpath: //input[@name='password']
     */
    public static final By PASSWORD_FIELD = By.xpath("//input[@name='password']");

    /**
     * Login Button
     * playwright: getByRole('button', { name: 'Login' }) [may display as 'Connexion']
     * xpath: //*[@id="app"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button
     */
    public static final By LOGIN_BUTTON =
            By.xpath("//*[@id='app']//form//button[@type='submit']");

    /**
     * Invalid Credentials Alert
     * xpath: //*[@id="app"]/div[1]/div/div[1]/div/div[2]/div[2]/div/div[1]/div[1]/p
     */
    public static final By INVALID_CREDENTIALS_ALERT =
            By.xpath("//*[@id='app']//div[contains(@class,'alert')]//p | //p[contains(@class,'oxd-text') and contains(text(),'Invalid')]");

    // ─── Dashboard Page ────────────────────────────────────────────────────────
    /**
     * Dashboard Heading
     * playwright: getByRole('heading', { name: 'Dashboard' })
     * xpath: //h6[normalize-space(.)='Dashboard']
     */
    public static final By DASHBOARD_HEADING =
            By.xpath("//h6[normalize-space(.)='Dashboard'] | //h6[contains(normalize-space(.),'Dashboard')]");

    /**
     * User Profile Menu (top right)
     * xpath: //*[@id="app"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/span
     */
    public static final By USER_PROFILE_MENU =
            By.xpath("//*[@id='app']//header//span[contains(@class,'oxd-userdropdown-tab')]");

    /**
     * Logout Menu Item
     * playwright: getByRole('menuitem', { name: 'Logout' })
     * xpath: //a[@role='menuitem' and contains(normalize-space(.),'Logout')]
     */
    public static final By LOGOUT_MENU_ITEM =
            By.xpath("//a[@role='menuitem' and contains(normalize-space(.),'Logout')] | //a[contains(@href,'/web/index.php/auth/logout')]");
}
