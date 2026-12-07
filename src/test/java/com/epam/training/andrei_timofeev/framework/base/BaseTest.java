package com.epam.training.andrei_timofeev.framework.base;

import com.epam.training.andrei_timofeev.framework.config.BrowserType;
import com.epam.training.andrei_timofeev.framework.config.ConfigurationManager;
import com.epam.training.andrei_timofeev.framework.driver.DriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Method;

@ExtendWith(ScreenshotExtension.class)
public abstract class BaseTest {

    protected final Logger log = LoggerFactory.getLogger(getClass());
    protected WebDriver driver;

    @BeforeEach
    protected void setUp(TestInfo info) {
        log.info("START: {}.{} {}", getClass().getSimpleName(),
                info.getTestMethod().map(Method::getName).orElse("?"), info.getDisplayName());
        ConfigurationManager cfg = ConfigurationManager.get();
        DriverManager.init(BrowserType.from(cfg.browser()));
        driver = DriverManager.get();
        log.info("Browser: {}, headless: {}", cfg.browser(), cfg.headless());
    }

    @AfterEach
    protected void tearDown(TestInfo info) {
        DriverManager.quit();
        driver = null;
        log.info("END: {}", info.getDisplayName());
    }
}