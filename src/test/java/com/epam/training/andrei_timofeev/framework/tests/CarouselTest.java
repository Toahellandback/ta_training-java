package com.epam.training.andrei_timofeev.framework.tests;

import com.epam.training.andrei_timofeev.framework.base.BaseTest;
import com.epam.training.andrei_timofeev.framework.pages.ArticlePage;
import com.epam.training.andrei_timofeev.framework.pages.HomePage;
import com.epam.training.andrei_timofeev.framework.pages.InsightsPage;
import com.epam.training.andrei_timofeev.framework.utils.Check;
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
        Check.isTrue(article.titleMatches(expected), "Article title matches carousel title: " + expected);
    }
}