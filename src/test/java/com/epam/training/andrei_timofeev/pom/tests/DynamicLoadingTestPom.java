package com.epam.training.andrei_timofeev.pom.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.epam.training.andrei_timofeev.pom.pages.DynamicLoadingPage;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class DynamicLoadingTestPom extends BaseTest {

    @ParameterizedTest
    @CsvSource({"Hello World!"})
    void helloWorldAppearsAfterLoadingFinishes(String expectedText) {
        DynamicLoadingPage page = new DynamicLoadingPage(driver);
        page.open();
        page.start();
        assertEquals(expectedText, page.getResultText());
    }
}