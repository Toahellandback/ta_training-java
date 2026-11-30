package com.epam.training.andrei_timofeev.pom.pages;

import java.util.List;
import java.util.regex.Pattern;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class JobDetailsPage extends BasePage {

    @FindBy(tagName = "h1")
    private List<WebElement> titles;

    @FindBy(tagName = "body")
    private WebElement body;

    public JobDetailsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public boolean mentions(String term) {
        firstVisible(titles);
        Pattern pattern = Pattern.compile(
                "(?<![\\p{L}\\p{N}])" + Pattern.quote(term) + "(?![\\p{L}\\p{N}])",
                Pattern.CASE_INSENSITIVE);
        return pattern.matcher(body.getText()).find();
    }
}