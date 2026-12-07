package com.epam.training.andrei_timofeev.framework.driver;

import com.epam.training.andrei_timofeev.framework.config.BrowserType;
import org.openqa.selenium.WebDriver;

public final class DriverManager {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {
    }

    public static void init(BrowserType type) {
        DRIVER.set(BrowserFactory.create(type));
    }

    public static WebDriver get() {
        WebDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException("WebDriver is not initialised");
        }
        return driver;
    }

    public static boolean isActive() {
        return DRIVER.get() != null;
    }

    public static void quit() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                DRIVER.remove();
            }
        }
    }
}