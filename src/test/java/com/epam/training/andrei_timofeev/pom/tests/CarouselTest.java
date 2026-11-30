package com.epam.training.andrei_timofeev.pom.tests;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.epam.training.andrei_timofeev.pom.pages.ArticlePage;
import com.epam.training.andrei_timofeev.pom.pages.HomePage;
import com.epam.training.andrei_timofeev.pom.pages.InsightsPage;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class CarouselTest extends BaseTest {

    @ParameterizedTest
    @CsvSource({"3"})
    void articleTitleShouldMatchCarouselTitle(int swipes) {
        HomePage home = new HomePage(driver);
        home.open();
        home.acceptCookies();
        home.openInsights();

        InsightsPage insights = new InsightsPage(driver);
        insights.showNextSlides(swipes);
        String expected = insights.activeArticleTitle();
        insights.openActiveArticle();

        ArticlePage article = new ArticlePage(driver);
        assertTrue(article.titleMatches(expected), "Article title does not match carousel title: " + expected);
    }
}