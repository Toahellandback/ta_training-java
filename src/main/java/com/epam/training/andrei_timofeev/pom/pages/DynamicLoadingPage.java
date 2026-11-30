package com.epam.training.andrei_timofeev.pom.pages;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DynamicLoadingPage extends BasePage {

    private static final String URL = "https://the-internet.herokuapp.com/dynamic_loading/1";

    @FindBy(css = "#start button")
    private WebElement startButton;

    @FindBy(id = "loading")
    private List<WebElement> loadingBars;

    @FindBy(css = "#finish h4")
    private WebElement resultText;

    public DynamicLoadingPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void open() {
        driver.get(URL);
    }

    public void start() {
        click(startButton);
    }

    public String getResultText() {
        wait.until((ExpectedCondition<Boolean>) d -> loadingBars.stream().noneMatch(WebElement::isDisplayed));
        wait.until(ExpectedConditions.visibilityOf(resultText));
        return resultText.getText().trim();
    }
}