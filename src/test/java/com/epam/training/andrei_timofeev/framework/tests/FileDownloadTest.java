package com.epam.training.andrei_timofeev.framework.tests;

import com.epam.training.andrei_timofeev.framework.base.BaseTest;
import com.epam.training.andrei_timofeev.framework.config.ConfigurationManager;
import com.epam.training.andrei_timofeev.framework.driver.DownloadWaiter;
import com.epam.training.andrei_timofeev.framework.pages.HomePage;
import com.epam.training.andrei_timofeev.framework.utils.Check;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileDownloadTest extends BaseTest {

    @ParameterizedTest
    @CsvSource({"Code_of_Ethical_Conduct.pdf"})
    void shouldDownloadCodeOfEthicalConductPdf(String fileName) throws IOException {
        ConfigurationManager cfg = ConfigurationManager.get();
        Path downloadDir = cfg.downloadDir();
        Files.createDirectories(downloadDir);
        Files.deleteIfExists(downloadDir.resolve(fileName));

        HomePage home = new HomePage(driver);
        home.open();
        home.acceptCookies();
        home.scrollToFooter();
        home.clickCodeOfConductLink();

        Path file = DownloadWaiter.waitForFile(downloadDir, fileName, cfg.downloadTimeout());

        Check.isTrue(Files.exists(file), "File " + fileName + " is downloaded to " + downloadDir);
    }
}