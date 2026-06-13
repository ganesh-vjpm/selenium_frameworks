package com.framework.utils;

import com.framework.config.ConfigReader;
import com.framework.driver.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * WaitUtils — all explicit/fluent wait helpers in one place.
 * Uses the configured explicit wait timeout from config.properties.
 */
public final class WaitUtils {

    private static final Logger log = LogManager.getLogger(WaitUtils.class);

    private WaitUtils() {}

    private static WebDriverWait getWait() {
        int timeout = ConfigReader.getInstance().getExplicitWait();
        return new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(timeout));
    }

    private static WebDriverWait getWait(int seconds) {
        return new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(seconds));
    }

    private static FluentWait<WebDriver> getFluentWait() {
        int timeout  = ConfigReader.getInstance().getExplicitWait();
        int pollingMs = ConfigReader.getInstance().getInt("fluent.wait.polling", 500);
        return new FluentWait<>(DriverManager.getDriver())
                .withTimeout(Duration.ofSeconds(timeout))
                .pollingEvery(Duration.ofMillis(pollingMs))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class);
    }

    // ─── Visibility ───────────────────────────────────────────────────────────

    public static WebElement waitForElementVisible(By locator) {
        log.debug("Wait for visible: {}", locator);
        return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitForElementVisible(By locator, int seconds) {
        return getWait(seconds).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitForVisible(WebElement element) {
        return getWait().until(ExpectedConditions.visibilityOf(element));
    }

    // ─── Clickable ────────────────────────────────────────────────────────────

    public static WebElement waitForElementClickable(By locator) {
        log.debug("Wait for clickable: {}", locator);
        return getWait().until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static WebElement waitForElementClickable(By locator, int seconds) {
        return getWait(seconds).until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static WebElement waitForClickable(WebElement element) {
        return getWait().until(ExpectedConditions.elementToBeClickable(element));
    }

    // ─── Presence ─────────────────────────────────────────────────────────────

    public static WebElement waitForPresence(By locator) {
        return getWait().until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    // ─── Invisibility ─────────────────────────────────────────────────────────

    public static boolean waitForInvisible(By locator) {
        return getWait().until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public static boolean waitForInvisible(By locator, int seconds) {
        return getWait(seconds).until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    // ─── Text ─────────────────────────────────────────────────────────────────

    public static boolean waitForTextPresent(By locator, String text) {
        return getWait().until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    public static boolean waitForTextInValue(By locator, String text) {
        return getWait().until(ExpectedConditions.textToBePresentInElementValue(locator, text));
    }

    // ─── URL / Title ──────────────────────────────────────────────────────────

    public static boolean waitForUrlContains(String fraction) {
        return getWait().until(ExpectedConditions.urlContains(fraction));
    }

    public static boolean waitForTitleContains(String title) {
        return getWait().until(ExpectedConditions.titleContains(title));
    }

    // ─── Alert ────────────────────────────────────────────────────────────────

    public static Alert waitForAlert() {
        return getWait().until(ExpectedConditions.alertIsPresent());
    }

    // ─── Frame ────────────────────────────────────────────────────────────────

    public static WebDriver waitForFrameAndSwitch(By locator) {
        return getWait().until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(locator));
    }

    public static WebDriver waitForFrameAndSwitch(int index) {
        return getWait().until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(index));
    }

    // ─── Attribute ────────────────────────────────────────────────────────────

    public static boolean waitForAttributeContains(By locator, String attribute, String value) {
        return getWait().until(ExpectedConditions.attributeContains(locator, attribute, value));
    }

    // ─── Fluent Wait ──────────────────────────────────────────────────────────

    public static <V> V fluentWait(ExpectedCondition<V> condition) {
        return getFluentWait().until(condition);
    }

    // ─── Static Sleep (use sparingly) ─────────────────────────────────────────

    public static void staticWait(long milliseconds) {
        log.warn("Static wait {} ms — consider replacing with explicit wait", milliseconds);
        try { Thread.sleep(milliseconds); } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
