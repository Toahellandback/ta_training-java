package com.epam.training.andrei_timofeev.framework.pages;

import com.epam.training.andrei_timofeev.framework.config.ConfigurationManager;
import io.qameta.allure.Allure;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriverException;

import java.time.Duration;
import java.util.List;

public class BasePage {

    @FindBy(id = "onetrust-accept-btn-handler")
    private List<WebElement> acceptCookiesButtons;

    protected final Logger log = LoggerFactory.getLogger(getClass());
    protected final WebDriver driver;
    protected final WebDriverWait wait;
    protected final WebDriverWait longWait;
    protected final Actions actions;
    private final WebDriverWait cookiesWait;

    protected BasePage(WebDriver driver) {
        ConfigurationManager cfg = ConfigurationManager.get();
        this.driver = driver;
        this.wait = new WebDriverWait(driver, cfg.explicitTimeout());
        this.longWait = new WebDriverWait(driver, cfg.longTimeout());
        this.cookiesWait = new WebDriverWait(driver, cfg.cookiesTimeout());
        this.actions = new Actions(driver);
        PageFactory.initElements(driver, this);
    }

    public void acceptCookies() {
        try {
            WebElement button = cookiesWait.until(
                    (ExpectedCondition<WebElement>) d -> visibleOrNull(acceptCookiesButtons));
            step("Click Accept cookies button", () -> {
                try {
                    wait.until(ExpectedConditions.elementToBeClickable(button)).click();
                } catch (WebDriverException e) {
                    log.info("Normal click failed ({}), using JS click", e.getClass().getSimpleName());
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", unwrap(button));
                }
            });
            wait.until((ExpectedCondition<Boolean>) d ->
                    acceptCookiesButtons.stream().noneMatch(b -> {
                        try {
                            return b.isDisplayed();
                        } catch (StaleElementReferenceException e) {
                            return false;
                        }
                    }));
        } catch (TimeoutException e) {
            log.info("Cookie banner was not shown");
        }
    }

    protected void openPath(String path) {
        openUrl(ConfigurationManager.get().baseUrl() + path);
    }

    protected void openUrl(String url) {
        step("Open " + url, () -> driver.get(url));
    }

    protected void waitForPageLoad() {
        longWait.until((ExpectedCondition<Boolean>) d ->
                "complete".equals(((JavascriptExecutor) d).executeScript("return document.readyState")));
    }

    protected WebElement firstVisible(List<WebElement> elements) {
        return wait.until((ExpectedCondition<WebElement>) d -> visibleOrNull(elements));
    }

    protected void click(WebElement element, String name) {
        step("Click " + name, () -> wait.until(ExpectedConditions.elementToBeClickable(element)).click());
    }

    protected void moveAndClick(WebElement element, String name) {
        step("Click " + name, () -> {
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block: 'center'});", unwrap(element));
            actions.moveToElement(element).click().perform();
        });
    }

    protected void type(WebElement element, String text, String name) {
        step("Type '" + text + "' into " + name, () -> {
            WebElement visible = wait.until(ExpectedConditions.visibilityOf(element));
            visible.clear();
            visible.sendKeys(text);
        });
    }

    protected String getText(WebElement element, String name) {
        String text = wait.until(ExpectedConditions.visibilityOf(element)).getText().trim();
        log.info("Text of {}: '{}'", name, text);
        return text;
    }

    protected void scrollTo(WebElement element, String name) {
        step("Scroll to " + name, () -> {
            WebElement visible = wait.until(ExpectedConditions.visibilityOf(element));
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});",
                    unwrap(visible));
        });
    }

    protected WebElement unwrap(WebElement element) {
        return element instanceof WrapsElement ? ((WrapsElement) element).getWrappedElement() : element;
    }

    private WebElement visibleOrNull(List<WebElement> elements) {
        return elements.stream().filter(WebElement::isDisplayed).findFirst().orElse(null);
    }

    private void step(String message, Runnable action) {
        log.info(message);
        Allure.step(message, action::run);
    }
}