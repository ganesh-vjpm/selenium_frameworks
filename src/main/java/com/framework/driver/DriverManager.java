package com.framework.driver;

import com.framework.config.ConfigReader;
import com.framework.constants.FrameworkConstants;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

/**
 * Thread-safe WebDriver factory using ThreadLocal.
 * Each thread (parallel test) owns its own driver instance.
 *
 * Usage:
 *   DriverManager.initDriver("chrome");
 *   WebDriver driver = DriverManager.getDriver();
 *   DriverManager.quitDriver();
 */
public final class DriverManager {

    private static final Logger log = LogManager.getLogger(DriverManager.class);
    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    private DriverManager() {}

    /** Initialise a new driver for the current thread. */
    public static void initDriver() {
        initDriver(ConfigReader.getInstance().getBrowser());
    }

    public static void initDriver(String browser) {
        if (driverThreadLocal.get() != null) {
            log.warn("Driver already initialised for this thread — skipping");
            return;
        }
        WebDriver driver = createDriver(browser.toLowerCase().trim());
        applyTimeouts(driver);
        if (ConfigReader.getInstance().getBoolean("browser.window.maximize", true)) {
            driver.manage().window().maximize();
        }
        driverThreadLocal.set(driver);
        log.info("Driver initialised: {} | Thread: {}", browser, Thread.currentThread().getName());
    }

    /** Returns the driver for the current thread. Never null after initDriver(). */
    public static WebDriver getDriver() {
        WebDriver driver = driverThreadLocal.get();
        if (driver == null) {
            throw new IllegalStateException("WebDriver not initialised for thread: "
                    + Thread.currentThread().getName() + ". Call initDriver() first.");
        }
        return driver;
    }

    /** Quit and remove driver for the current thread. */
    public static void quitDriver() {
        WebDriver driver = driverThreadLocal.get();
        if (driver != null) {
            try {
                driver.quit();
                log.info("Driver quit successfully | Thread: {}", Thread.currentThread().getName());
            } catch (Exception e) {
                log.error("Error quitting driver: {}", e.getMessage());
            } finally {
                driverThreadLocal.remove();
            }
        }
    }

    // ─── Private helpers ──────────────────────────────────────────────────────

    private static WebDriver createDriver(String browser) {
        boolean headless = ConfigReader.getInstance().isHeadless();
        switch (browser) {
            case FrameworkConstants.CHROME:
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--no-sandbox", "--disable-dev-shm-usage", "--disable-gpu");
                chromeOptions.addArguments("--remote-allow-origins=*");
                if (headless) chromeOptions.addArguments("--headless=new");
                return new ChromeDriver(chromeOptions);

            case FrameworkConstants.FIREFOX:
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                if (headless) firefoxOptions.addArguments("--headless");
                return new FirefoxDriver(firefoxOptions);

            case FrameworkConstants.EDGE:
                WebDriverManager.edgedriver().setup();
                EdgeOptions edgeOptions = new EdgeOptions();
                if (headless) edgeOptions.addArguments("--headless=new");
                return new EdgeDriver(edgeOptions);

            default:
                log.warn("Unknown browser '{}' — defaulting to Chrome", browser);
                WebDriverManager.chromedriver().setup();
                return new ChromeDriver(new ChromeOptions());
        }
    }

    private static void applyTimeouts(WebDriver driver) {
        ConfigReader cfg = ConfigReader.getInstance();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(cfg.getImplicitWait()));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(
                cfg.getInt("page.load.timeout", FrameworkConstants.PAGE_LOAD_TIMEOUT_SEC)));
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(
                cfg.getInt("script.timeout", 30)));
    }
}
