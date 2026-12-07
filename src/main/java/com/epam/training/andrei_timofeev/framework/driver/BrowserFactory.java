package com.epam.training.andrei_timofeev.framework.driver;

import com.epam.training.andrei_timofeev.framework.config.BrowserType;
import com.epam.training.andrei_timofeev.framework.config.ConfigurationManager;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

import static com.epam.training.andrei_timofeev.framework.config.BrowserType.CHROME;
import static com.epam.training.andrei_timofeev.framework.config.BrowserType.FIREFOX;

public final class BrowserFactory {

    private BrowserFactory() {
    }

    public static WebDriver create(BrowserType type) {
        ConfigurationManager cfg = ConfigurationManager.get();
        Path downloads = cfg.downloadDir();
        try {
            Files.createDirectories(downloads);
        } catch (IOException e) {
            throw new IllegalStateException("Cannot create download dir " + downloads, e);
        }

        WebDriver driver = switch (type) {
            case CHROME -> new ChromeDriver(chromeOptions(cfg, downloads));
            case FIREFOX -> new FirefoxDriver(firefoxOptions(cfg, downloads));
        };

        driver.manage().timeouts().pageLoadTimeout(cfg.pageLoadTimeout());
        if (!cfg.headless()) {
            driver.manage().window().setSize(new Dimension(cfg.windowWidth(), cfg.windowHeight()));
        }
        return driver;
    }

    private static ChromeOptions chromeOptions(ConfigurationManager cfg, Path downloads) {
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", downloads.toString());
        prefs.put("download.prompt_for_download", false);
        prefs.put("plugins.always_open_pdf_externally", true);
        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--window-size=" + cfg.windowWidth() + "," + cfg.windowHeight());
        options.addArguments("--disable-notifications", "--remote-allow-origins=*");
        if (cfg.headless()) {
            options.addArguments("--headless=new");
        }
        return options;
    }

    private static FirefoxOptions firefoxOptions(ConfigurationManager cfg, Path downloads) {
        FirefoxOptions options = new FirefoxOptions();
        options.addPreference("browser.download.folderList", 2);
        options.addPreference("browser.download.dir", downloads.toString());
        options.addPreference("browser.helperApps.neverAsk.saveToDisk",
                "application/pdf,application/octet-stream,application/zip,text/csv");
        options.addPreference("pdfjs.disabled", true);
        if (cfg.headless()) {
            options.addArguments("-headless");
            options.addArguments("--width=" + cfg.windowWidth(), "--height=" + cfg.windowHeight());
        }
        return options;
    }
}