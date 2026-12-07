package com.epam.training.andrei_timofeev.framework.utils;

import io.qameta.allure.Allure;
import org.junit.jupiter.api.Assertions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Check {

    private static final Logger log = LoggerFactory.getLogger(Check.class);

    private Check() {
    }

    public static void isTrue(boolean condition, String message) {
        Allure.step("Assert: " + message, () -> {
            try {
                Assertions.assertTrue(condition, message);
                log.info("ASSERT PASSED: {}", message);
            } catch (AssertionError e) {
                log.error("ASSERT FAILED: {}", message);
                throw e;
            }
        });
    }

    public static void equal(Object expected, Object actual, String message) {
        Allure.step("Assert: " + message, () -> {
            try {
                Assertions.assertEquals(expected, actual, message);
                log.info("ASSERT PASSED: {} [{}]", message, actual);
            } catch (AssertionError e) {
                log.error("ASSERT FAILED: {} expected={} actual={}", message, expected, actual);
                throw e;
            }
        });
    }
}