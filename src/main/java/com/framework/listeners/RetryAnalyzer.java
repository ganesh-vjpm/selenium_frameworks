package com.framework.listeners;

import com.framework.constants.FrameworkConstants;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/**
 * RetryAnalyzer — retries a failed test up to RETRY_COUNT times.
 * Apply via @Test(retryAnalyzer = RetryAnalyzer.class) or globally via TestListenerAdapter.
 */
public class RetryAnalyzer implements IRetryAnalyzer {

    private static final Logger log = LogManager.getLogger(RetryAnalyzer.class);
    private int retryCount = 0;

    @Override
    public boolean retry(ITestResult result) {
        if (retryCount < FrameworkConstants.RETRY_COUNT) {
            retryCount++;
            log.warn("Retrying test '{}' — attempt {} of {}",
                    result.getName(), retryCount, FrameworkConstants.RETRY_COUNT);
            return true;
        }
        return false;
    }
}
