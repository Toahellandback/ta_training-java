package com.epam.training.andrei_timofeev.pom.pages;

import java.util.List;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;

public class ArticlePage extends BasePage {

    @FindBy(tagName = "h1")
    private List<WebElement> headings;

    public ArticlePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public boolean titleMatches(String expected) {
        waitForPageLoad();
        try {
            wait.until((ExpectedCondition<Boolean>) d -> headings.stream()
                    .filter(WebElement::isDisplayed)
                    .anyMatch(h -> normalize(h.getText()).equals(normalize(expected))));
            return true;
        } catch (TimeoutException e) {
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