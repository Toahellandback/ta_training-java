package com.epam.training.andrei_timofeev.framework.tests;

import com.epam.training.andrei_timofeev.framework.base.BaseTest;
import com.epam.training.andrei_timofeev.framework.pages.DynamicLoadingPage;
import com.epam.training.andrei_timofeev.framework.utils.Check;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class DynamicLoadingTest extends BaseTest {

    @ParameterizedTest
    @CsvSource({"Hello World!"})
    void helloWorldAppearsAfterLoadingFinishes(String expectedText) {
        DynamicLoadingPage page = new DynamicLoadingPage(driver);
        page.open();
        page.start();
        Check.equal(expectedText, page.getResultText(), "Text after loading finishes");
    }
}