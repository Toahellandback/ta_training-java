package com.epam.training.andrei_timofeev.framework.pages;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;

import java.util.List;

public class ArticlePage extends BasePage {

    @FindBy(tagName = "h1")
    private List<WebElement> headings;

    public ArticlePage(WebDriver driver) {
        super(driver);
    }

    public boolean titleMatches(String expected) {
        waitForPageLoad();
        try {
            wait.until((ExpectedCondition<Boolean>) d -> headings.stream()
                    .filter(WebElement::isDisplayed)
                    .anyMatch(h -> normalize(h.getText()).equals(normalize(expected))));
            return true;
        } catch (TimeoutException e) {
            log.info("No visible h1 matches '{}'", expected);
            return false;
        }
    }

    private String normalize(String text) {
        return text.replace('’', '\'')
                .replace('‘', '\'')
                .replaceAll("[\\s\\u00A0]+", " ")
                .trim()
                .toLowerCase();
    }
}