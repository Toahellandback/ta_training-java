package com.epam.training.andrei_timofeev.framework.pages;

import com.epam.training.andrei_timofeev.framework.config.ConfigurationManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;

import java.util.List;

public class DynamicLoadingPage extends BasePage {

    @FindBy(css = "#start button")
    private WebElement startButton;

    @FindBy(id = "loading")
    private List<WebElement> loadingBars;

    @FindBy(css = "#finish h4")
    private WebElement resultText;

    public DynamicLoadingPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        openUrl(ConfigurationManager.get().internetUrl() + "/dynamic_loading/1");
    }

    public void start() {
        click(startButton, "Start button");
    }

    public String getResultText() {
        wait.until((ExpectedCondition<Boolean>) d -> loadingBars.stream().noneMatch(WebElement::isDisplayed));
        return getText(resultText, "result text");
    }
}