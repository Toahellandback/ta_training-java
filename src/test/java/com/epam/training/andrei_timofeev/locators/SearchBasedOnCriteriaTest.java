package com.epam.training.andrei_timofeev.locators;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.regex.Pattern;

public class SearchBasedOnCriteriaTest {
     private WebDriver driver;
     private WebDriverWait wait;
     private WebDriverWait longWait;

     private final By acceptCookiesBtn = By.id("onetrust-accept-btn-handler");
     private final By careersLink = By.linkText("Careers");
     private final By startYourSearchLink = By.partialLinkText("START YOUR SEARCH HERE");
     private final By locationDropdownValue = By.cssSelector("[data-testid='dropdown-value']");
     private final By keywordsInput = By.name("search");
     private final By searchButton = By.cssSelector("button[name='submit_search_box_button']");
     private final By jobTitleLink = By.cssSelector("a[data-testid='job-card-link']");
     private final By jobPageTitle = By.tagName("h1");
     private final By pageBody = By.tagName("body");
     private final By remoteFilterCheckbox = By.xpath("//input[@type='checkbox' and @name='vacancy_type-Remote']");
     private final By remoteFilterLabel = By.xpath("//input[@name='vacancy_type-Remote']/following-sibling::label");

    @BeforeEach
     void setUp() {
         driver = new ChromeDriver();
         driver.manage().window().maximize();
         wait = new WebDriverWait(driver, Duration.ofSeconds(15));
         longWait = new WebDriverWait(driver, Duration.ofSeconds(25));
     }

     @ParameterizedTest
     @CsvSource({"All available countries, Java"})
     void shouldSearchPositionByCriteriaAndValidateLanguage(String location, String language) {
         driver.get("https://www.epam.com/");
         waitForPageToLoad(longWait);
         acceptCookies();

         click(careersLink);
         wait.until(ExpectedConditions.urlContains("/careers"));

         click(startYourSearchLink);
         wait.until(ExpectedConditions.urlContains("careers.epam.com"));
         waitForPageToLoad(longWait);
         acceptCookies();

         selectLocation(location);

         enterKeyword(language);

         click(remoteFilterLabel);
         wait.until((ExpectedCondition<Boolean>) d -> d.findElement(remoteFilterCheckbox).isSelected());
         wait.until(ExpectedConditions.urlContains("vacancy_type=remote"));

         enterKeyword(language);

         click(searchButton);
         wait.until(ExpectedConditions.urlContains("search="));

         WebElement lastJob = lastVisible(jobTitleLink);
         ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", lastJob);
         wait.until(ExpectedConditions.elementToBeClickable(lastJob)).click();

         wait.until(ExpectedConditions.urlContains("/vacancy/"));
         firstVisible(jobPageTitle);

         String pageText = driver.findElement(pageBody).getText();
         assertTrue(containsWord(pageText, language), "Job description does not mention " + language);
     }


    @AfterEach
     void tearDown() {
         if (driver != null) {
             driver.quit();
         }
     }

    private WebElement firstVisible(By locator) {
        return wait.until((ExpectedCondition<WebElement>) d -> d.findElements(locator).stream()
                .filter(WebElement::isDisplayed)
                .findFirst()
                .orElse(null));
    }

    private WebElement lastVisible(By locator) {
        return wait.until((ExpectedCondition<WebElement>) d -> {
            List<WebElement> visible = d.findElements(locator).stream()
                    .filter(WebElement::isDisplayed)
                    .toList();
            return visible.isEmpty() ? null : visible.get(visible.size() - 1);
        });
    }

    private void click(By locator) {
        WebElement element = firstVisible(locator);
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    private void waitForPageToLoad(WebDriverWait waiter) {
        waiter.until((ExpectedCondition<Boolean>) d ->
                "complete".equals(((JavascriptExecutor) d).executeScript("return document.readyState")));
    }

    private void acceptCookies() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.elementToBeClickable(acceptCookiesBtn))
                    .click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(acceptCookiesBtn));
        } catch (TimeoutException ignored) {
        }
    }

    private void selectLocation(String location) {
        WebElement current = firstVisible(locationDropdownValue);
        if (!current.getText().trim().equalsIgnoreCase(location)) {
            current.click();
            click(By.xpath("//div[contains(@class,'dropdown__option') and normalize-space(.)='" + location + "']"));
        }
    }

    private boolean containsWord(String text, String word) {
        Pattern pattern = Pattern.compile(
                "(?<![\\p{L}\\p{N}])" + Pattern.quote(word) + "(?![\\p{L}\\p{N}])",
                Pattern.CASE_INSENSITIVE);
        return pattern.matcher(text).find();
    }

    private void enterKeyword(String keyword) {
        WebElement input = firstVisible(keywordsInput);
        if (!keyword.equals(input.getAttribute("value"))) {
            input.clear();
            input.sendKeys(keyword);
        }
        wait.until((ExpectedCondition<Boolean>) d -> d.findElements(keywordsInput).stream()
                .filter(WebElement::isDisplayed)
                .anyMatch(e -> keyword.equals(e.getAttribute("value"))));
    }
}

