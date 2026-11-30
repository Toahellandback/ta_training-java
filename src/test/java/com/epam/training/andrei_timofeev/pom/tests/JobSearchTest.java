package com.epam.training.andrei_timofeev.pom.tests;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.epam.training.andrei_timofeev.pom.pages.HomePage;
import com.epam.training.andrei_timofeev.pom.pages.JobDetailsPage;
import com.epam.training.andrei_timofeev.pom.pages.JobSearchPage;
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
        assertTrue(details.mentions(language), "Job description does not mention " + language);
    }
}