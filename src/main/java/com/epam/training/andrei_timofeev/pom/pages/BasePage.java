package com.epam.training.andrei_timofeev.pom.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BasePage {

    @FindBy(id = "onetrust-accept-btn-handler")
    private List<WebElement> acceptCookiesButtons;

    protected final WebDriver driver;
    protected final WebDriverWait wait;
    protected final WebDriverWait longWait;
    protected final Actions actions;

    protected  BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.longWait = new WebDriverWait(driver, Duration.ofSeconds(25));
        this.actions = new Actions(driver);
    }

    public void acceptCookies() {
        try {
            WebElement button = new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until((ExpectedCondition<WebElement>) d -> visibleOrNull(acceptCookiesButtons));
            button.click();
            wait.until((ExpectedCondition<Boolean>) d ->
                    acceptCookiesButtons.stream().noneMatch(WebElement::isDisplayed));
        } catch (TimeoutException ignored) {
        }
    }


    protected void waitForPageLoad() {
        longWait.until((ExpectedCondition<Boolean>) d ->
                "complete".equals(((JavascriptExecutor) d).executeScript("return document.readyState")));
    }

    protected WebElement firstVisible(List<WebElement> elements) {
        return wait.until((ExpectedCondition<WebElement>) d -> visibleOrNull(elements));
    }

    protected void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    protected WebElement unwrap(WebElement element) {
        return element instanceof WrapsElement ? ((WrapsElement) element).getWrappedElement() : element;
    }

    private WebElement visibleOrNull(List<WebElement> elements) {
        return elements.stream().filter(WebElement::isDisplayed).findFirst().orElse(null);
    }
}
