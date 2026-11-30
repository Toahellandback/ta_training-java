package com.epam.training.andrei_timofeev.pom.tests;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.epam.training.andrei_timofeev.pom.core.DownloadWaiter;
import com.epam.training.andrei_timofeev.pom.core.DriverFactory;
import com.epam.training.andrei_timofeev.pom.pages.HomePage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.WebDriver;

public class FileDownloadTest extends BaseTest {

    @TempDir
    Path downloadDir;

    @Override
    protected WebDriver createDriver() {
        return DriverFactory.createChromeDriver(downloadDir);
    }

    @ParameterizedTest
    @CsvSource({"Code_of_Ethical_Conduct.pdf"})
    void shouldDownloadCodeOfEthicalConductPdf(String fileName) {
        HomePage home = new HomePage(driver);
        home.open();
        home.acceptCookies();
        home.scrollToFooter();
        home.clickCodeOfConductLink();

        Path file = DownloadWaiter.waitForFile(downloadDir, fileName, Duration.ofSeconds(60));

        assertTrue(Files.exists(file), "File " + fileName + " was not found in " + downloadDir);
    }
}