package com.epam.training.andrei_timofeev.pom.tests;

import com.epam.training.andrei_timofeev.pom.core.DriverFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

public abstract class BaseTest {

    protected WebDriver driver;

    protected WebDriver createDriver() {
        return DriverFactory.createChromeDriver();
    }

    @BeforeEach
    protected void setUp() {
        driver = createDriver();
    }

    @AfterEach
    protected void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}