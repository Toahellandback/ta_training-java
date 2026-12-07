package com.epam.training.andrei_timofeev.framework.tests;

import com.epam.training.andrei_timofeev.framework.base.BaseTest;
import com.epam.training.andrei_timofeev.framework.pages.HomePage;
import com.epam.training.andrei_timofeev.framework.pages.JobDetailsPage;
import com.epam.training.andrei_timofeev.framework.pages.JobSearchPage;
import com.epam.training.andrei_timofeev.framework.utils.Check;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class JobSearchTest extends BaseTest {

    @ParameterizedTest
    @CsvSource({"All available countries, Java"})
    void shouldSearchPositionByCriteriaAndValidateLanguage(String location, String language) {
        HomePage home = new HomePage(driver);
        home.open();
        home.acceptCookies();
        home.openCareers();
        home.startSearch();

        JobSearchPage search = new JobSearchPage(driver);
        search.acceptCookies();
        search.selectLocation(location);
        search.enterKeyword(language);
        search.selectRemote();
        search.enterKeyword(language);
        search.search();
        search.openLatestJob();

        JobDetailsPage details = new JobDetailsPage(driver);
        Check.isTrue(details.mentions(language), "Job description mentions " + language);
    }
}