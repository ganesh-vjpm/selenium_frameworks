package com.framework.base;

import com.framework.config.ConfigReader;
import com.framework.driver.DriverManager;
import com.framework.utils.WaitUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

/**
 * BasePage — parent of every Page Actions class.
 * Provides protected helper wrappers used in all page action methods.
 * Reduces boilerplate and centralises waits/logging/error handling.
 */
public abstract class BasePage {

    protected final Logger log = LogManager.getLogger(getClass());
    protected final ConfigReader config = ConfigReader.getInstance();

    protected BasePage() {
        PageFactory.initElements(DriverManager.getDriver(), this);
    }

    // ─── Navigation ───────────────────────────────────────────────────────────

    protected void navigateTo(String url) {
        log.info("Navigating to: {}", url);
        DriverManager.getDriver().get(url);
    }

    // ─── Click ────────────────────────────────────────────────────────────────

    protected void click(By locator) {
        log.info("Click: {}", locator);
        WaitUtils.waitForElementClickable(locator).click();
    }

    protected void click(WebElement element) {
        log.info("Click: {}", element);
        WaitUtils.waitForClickable(element).click();
    }

    protected void jsClick(By locator) {
        log.info("JS Click: {}", locator);
        WebElement el = WaitUtils.waitForElementVisible(locator);
        ((JavascriptExecutor) DriverManager.getDriver()).executeScript("arguments[0].click();", el);
    }

    /** JS-based type — bypasses ad overlays that intercept sendKeys focus events */
    protected void jsType(By locator, String text) {
        log.info("JS Type '{}' into: {}", text, locator);
        WebElement el = WaitUtils.waitForElementVisible(locator);
        ((JavascriptExecutor) DriverManager.getDriver())
                .executeScript("arguments[0].value='';", el);
        ((JavascriptExecutor) DriverManager.getDriver())
                .executeScript("arguments[0].value=arguments[1];", el, text);
        // trigger change event so Angular/React listeners fire
        ((JavascriptExecutor) DriverManager.getDriver())
                .executeScript("arguments[0].dispatchEvent(new Event('input',{bubbles:true}));", el);
    }

    protected void doubleClick(By locator) {
        log.info("Double-click: {}", locator);
        WebElement el = WaitUtils.waitForElementClickable(locator);
        new Actions(DriverManager.getDriver()).doubleClick(el).perform();
    }

    protected void rightClick(By locator) {
        log.info("Right-click: {}", locator);
        WebElement el = WaitUtils.waitForElementClickable(locator);
        new Actions(DriverManager.getDriver()).contextClick(el).perform();
    }

    // ─── Input ────────────────────────────────────────────────────────────────

    protected void type(By locator, String text) {
        log.info("Type '{}' into: {}", text, locator);
        WebElement el = WaitUtils.waitForElementVisible(locator);
        el.clear();
        el.sendKeys(text);
    }

    protected void clearAndType(By locator, String text) {
        log.info("Clear and type '{}' into: {}", text, locator);
        WebElement el = WaitUtils.waitForElementVisible(locator);
        el.clear();
        el.sendKeys(Keys.CONTROL + "a");
        el.sendKeys(text);
    }

    protected void typeSlowly(By locator, String text) {
        log.info("Type slowly '{}' into: {}", text, locator);
        WebElement el = WaitUtils.waitForElementVisible(locator);
        el.clear();
        for (char c : text.toCharArray()) {
            el.sendKeys(String.valueOf(c));
        }
    }

    // ─── Select / Dropdown ────────────────────────────────────────────────────

    protected void selectByVisibleText(By locator, String text) {
        log.info("Select '{}' from: {}", text, locator);
        new Select(WaitUtils.waitForElementVisible(locator)).selectByVisibleText(text);
    }

    protected void selectByValue(By locator, String value) {
        log.info("Select by value '{}' from: {}", value, locator);
        new Select(WaitUtils.waitForElementVisible(locator)).selectByValue(value);
    }

    protected void selectByIndex(By locator, int index) {
        log.info("Select by index '{}' from: {}", index, locator);
        new Select(WaitUtils.waitForElementVisible(locator)).selectByIndex(index);
    }

    // ─── Get Text / Attribute ─────────────────────────────────────────────────

    protected String getText(By locator) {
        String text = WaitUtils.waitForElementVisible(locator).getText();
        log.info("getText from {}: '{}'", locator, text);
        return text;
    }

    protected String getAttribute(By locator, String attribute) {
        return WaitUtils.waitForElementVisible(locator).getAttribute(attribute);
    }

    protected String getInputValue(By locator) {
        return getAttribute(locator, "value");
    }

    // ─── Visibility Checks ────────────────────────────────────────────────────

    protected boolean isDisplayed(By locator) {
        try {
            return DriverManager.getDriver().findElement(locator).isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException e) {
            return false;
        }
    }

    protected boolean isEnabled(By locator) {
        try {
            return WaitUtils.waitForElementVisible(locator).isEnabled();
        } catch (Exception e) {
            return false;
        }
    }

    protected boolean isSelected(By locator) {
        try {
            return WaitUtils.waitForElementVisible(locator).isSelected();
        } catch (Exception e) {
            return false;
        }
    }

    // ─── Wait-for helpers ─────────────────────────────────────────────────────

    protected WebElement waitForVisible(By locator) {
        return WaitUtils.waitForElementVisible(locator);
    }

    protected WebElement waitForClickable(By locator) {
        return WaitUtils.waitForElementClickable(locator);
    }

    // ─── List ─────────────────────────────────────────────────────────────────

    protected List<WebElement> findAll(By locator) {
        return DriverManager.getDriver().findElements(locator);
    }

    protected int countElements(By locator) {
        return findAll(locator).size();
    }

    // ─── Scroll ───────────────────────────────────────────────────────────────

    protected void scrollToElement(By locator) {
        WebElement el = WaitUtils.waitForElementVisible(locator);
        ((JavascriptExecutor) DriverManager.getDriver())
                .executeScript("arguments[0].scrollIntoView({block:'center'});", el);
    }

    protected void scrollToTop() {
        ((JavascriptExecutor) DriverManager.getDriver()).executeScript("window.scrollTo(0, 0);");
    }

    protected void scrollToBottom() {
        ((JavascriptExecutor) DriverManager.getDriver()).executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    // ─── Hover ────────────────────────────────────────────────────────────────

    protected void hover(By locator) {
        log.info("Hover: {}", locator);
        WebElement el = WaitUtils.waitForElementVisible(locator);
        new Actions(DriverManager.getDriver()).moveToElement(el).perform();
    }

    // ─── Window / Frame ───────────────────────────────────────────────────────

    protected void switchToFrameByLocator(By locator) {
        log.info("Switch to frame: {}", locator);
        WebElement frame = WaitUtils.waitForElementVisible(locator);
        DriverManager.getDriver().switchTo().frame(frame);
    }

    protected void switchToFrameByIndex(int index) {
        DriverManager.getDriver().switchTo().frame(index);
    }

    protected void switchToDefaultContent() {
        DriverManager.getDriver().switchTo().defaultContent();
    }

    protected void switchToNewWindow(String originalHandle) {
        for (String handle : DriverManager.getDriver().getWindowHandles()) {
            if (!handle.equals(originalHandle)) {
                DriverManager.getDriver().switchTo().window(handle);
                break;
            }
        }
    }

    protected String getCurrentWindowHandle() {
        return DriverManager.getDriver().getWindowHandle();
    }

    // ─── Alert ────────────────────────────────────────────────────────────────

    protected void acceptAlert() {
        WaitUtils.waitForAlert().accept();
    }

    protected void dismissAlert() {
        WaitUtils.waitForAlert().dismiss();
    }

    protected String getAlertText() {
        return WaitUtils.waitForAlert().getText();
    }

    // ─── URL / Title ──────────────────────────────────────────────────────────

    protected String getCurrentUrl() {
        return DriverManager.getDriver().getCurrentUrl();
    }

    protected String getPageTitle() {
        return DriverManager.getDriver().getTitle();
    }
}
