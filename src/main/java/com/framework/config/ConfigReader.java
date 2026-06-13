package com.framework.config;

import com.framework.constants.FrameworkConstants;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Thread-safe singleton ConfigReader.
 * Reads config.properties once and caches. System properties override file values
 * (enables CI -Dbrowser=firefox override pattern).
 */
public final class ConfigReader {

    private static final Logger log = LogManager.getLogger(ConfigReader.class);
    private static final String CONFIG_FILE = "src/main/resources/config.properties";
    private static volatile ConfigReader instance;
    private final Properties properties;

    private ConfigReader() {
        properties = new Properties();
        loadProperties();
    }

    public static ConfigReader getInstance() {
        if (instance == null) {
            synchronized (ConfigReader.class) {
                if (instance == null) {
                    instance = new ConfigReader();
                }
            }
        }
        return instance;
    }

    private void loadProperties() {
        try (InputStream is = new FileInputStream(CONFIG_FILE)) {
            properties.load(is);
            log.info("Configuration loaded from: {}", CONFIG_FILE);
        } catch (IOException e) {
            log.warn("Could not load config file '{}', falling back to classpath resource", CONFIG_FILE);
            try (InputStream is = getClass().getClassLoader().getResourceAsStream("config.properties")) {
                if (is != null) {
                    properties.load(is);
                    log.info("Configuration loaded from classpath resource");
                } else {
                    log.error("No config.properties found anywhere — using hardcoded defaults");
                }
            } catch (IOException ex) {
                log.error("Failed to load config.properties: {}", ex.getMessage());
            }
        }
    }

    /** Get property value. System property overrides file property. */
    public String get(String key) {
        String sysVal = System.getProperty(key);
        if (sysVal != null && !sysVal.isBlank()) return sysVal;
        String val = properties.getProperty(key);
        if (val == null) {
            log.warn("Property '{}' not found in config", key);
            return FrameworkConstants.EMPTY;
        }
        return val.trim();
    }

    public String get(String key, String defaultValue) {
        String val = get(key);
        return (val == null || val.isBlank()) ? defaultValue : val;
    }

    public int getInt(String key, int defaultValue) {
        try {
            return Integer.parseInt(get(key).trim());
        } catch (NumberFormatException e) {
            log.warn("Could not parse '{}' as int — using default {}", key, defaultValue);
            return defaultValue;
        }
    }

    public boolean getBoolean(String key, boolean defaultValue) {
        String val = get(key);
        if (val == null || val.isBlank()) return defaultValue;
        return Boolean.parseBoolean(val.trim());
    }

    // ── Convenience accessors ──────────────────────────────────────────────────
    public String getBrowser()     { return get(FrameworkConstants.CONFIG_BROWSER,  FrameworkConstants.CHROME); }
    public boolean isHeadless()    { return getBoolean(FrameworkConstants.CONFIG_HEADLESS, false); }
    public int getImplicitWait()   { return getInt(FrameworkConstants.CONFIG_IMPLICIT, FrameworkConstants.IMPLICIT_WAIT_SEC); }
    public int getExplicitWait()   { return getInt(FrameworkConstants.CONFIG_EXPLICIT, FrameworkConstants.EXPLICIT_WAIT_SEC); }
}
