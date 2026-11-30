package com.epam.training.andrei_timofeev.pom.core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver createChromeDriver() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();;
        return driver;
    }

    public static WebDriver createChromeDriver(Path downloadDir) {
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", downloadDir.toAbsolutePath().toString());
        prefs.put("download.prompt_for_download", false);
        prefs.put("plugins.always_open_pdf_externally", true);
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", prefs);
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        return driver;
    }
}
