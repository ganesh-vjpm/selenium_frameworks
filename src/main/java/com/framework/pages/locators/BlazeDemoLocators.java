package com.framework.pages.locators;

import org.openqa.selenium.By;

/**
 * BlazeDemoLocators — all element locators for http://blazedemo.com
 * Sourced from TC_002 (Standard Flight Booking - Boston to London).
 */
public final class BlazeDemoLocators {

    private BlazeDemoLocators() {}

    // ─── Home Page ─────────────────────────────────────────────────────────────
    /** Departure City Dropdown */
    public static final By DEPARTURE_CITY_DROPDOWN =
            By.xpath("//select[@name='fromPort']");

    /** Destination City Dropdown */
    public static final By DESTINATION_CITY_DROPDOWN =
            By.xpath("//select[@name='toPort']");

    /** Find Flights Button */
    public static final By FIND_FLIGHTS_BUTTON =
            By.xpath("//input[@type='submit' and @value='Find Flights'] | //button[contains(normalize-space(.),'Find Flights')]");

    // ─── Flight Results Page ───────────────────────────────────────────────────
    /** Choose This Flight Button (first flight) */
    public static final By CHOOSE_THIS_FLIGHT_FIRST =
            By.xpath("(//input[@type='submit' and @value='Choose This Flight'])[1]");

    /** Choose This Flight Button (last flight - Lufthansa) */
    public static final By CHOOSE_THIS_FLIGHT_LAST =
            By.xpath("(//input[@type='submit' and @value='Choose This Flight'])[last()]");

    // ─── Purchase Page ─────────────────────────────────────────────────────────
    /** Name Field */
    public static final By NAME_FIELD =
            By.xpath("//input[@id='inputName' or @name='inputName']");

    /** Address Field */
    public static final By ADDRESS_FIELD =
            By.xpath("//input[@id='address' or @name='address']");

    /** City Field */
    public static final By CITY_FIELD =
            By.xpath("//input[@id='city' or @name='city']");

    /** State Field */
    public static final By STATE_FIELD =
            By.xpath("//input[@id='state' or @name='state']");

    /** Zip Code Field */
    public static final By ZIP_CODE_FIELD =
            By.xpath("//input[@id='zipCode' or @name='zipCode']");

    /** Credit Card Number Field */
    public static final By CREDIT_CARD_NUMBER_FIELD =
            By.xpath("//input[@id='creditCardNumber' or @name='creditCardNumber']");

    /** Name On Card Field */
    public static final By NAME_ON_CARD_FIELD =
            By.xpath("//input[@id='nameOnCard' or @name='nameOnCard']");

    /** Month Field */
    public static final By MONTH_FIELD =
            By.xpath("//input[@id='creditCardMonth' or @name='creditCardMonth']");

    /** Year Field */
    public static final By YEAR_FIELD =
            By.xpath("//input[@id='creditCardYear' or @name='creditCardYear']");

    /** Purchase Flight Button */
    public static final By PURCHASE_FLIGHT_BUTTON =
            By.xpath("//input[@type='submit' and @value='Purchase Flight'] | //button[contains(normalize-space(.),'Purchase Flight')]");

    // ─── Confirmation Page ─────────────────────────────────────────────────────
    /** Confirmation Heading */
    public static final By CONFIRMATION_HEADING =
            By.xpath("//h1[contains(normalize-space(.),'Thank you for your purchase')]");
}
