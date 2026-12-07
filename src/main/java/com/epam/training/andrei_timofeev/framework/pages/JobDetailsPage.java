package com.epam.training.andrei_timofeev.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;
import java.util.regex.Pattern;

public class JobDetailsPage extends BasePage {

    @FindBy(tagName = "h1")
    private List<WebElement> titles;

    @FindBy(tagName = "body")
    private WebElement body;

    public JobDetailsPage(WebDriver driver) {
        super(driver);
    }

    public boolean mentions(String term) {
        firstVisible(titles);
        Pattern pattern = Pattern.compile(
                "(?<![\\p{L}\\p{N}])" + Pattern.quote(term) + "(?![\\p{L}\\p{N}])",
                Pattern.CASE_INSENSITIVE);
        boolean found = pattern.matcher(body.getText()).find();
        log.info("Job description mentions '{}': {}", term, found);
        return found;
    }
}