package com.epam.training.andrei_timofeev.framework.pages;

import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class JobSearchPage extends BasePage {

    @FindBy(css = "[data-testid='dropdown-value']")
    private List<WebElement> locationValues;

    @FindBy(css = "div[class*='dropdown__option']")
    private List<WebElement> locationOptions;

    @FindBy(name = "search")
    private List<WebElement> keywordInputs;

    @FindBy(xpath = "//input[@name='vacancy_type-Remote']/following-sibling::label")
    private List<WebElement> remoteLabels;

    @FindBy(xpath = "//input[@type='checkbox' and @name='vacancy_type-Remote']")
    private WebElement remoteCheckbox;

    @FindBy(css = "button[name='submit_search_box_button']")
    private List<WebElement> searchButtons;

    @FindBy(css = "a[data-testid='job-card-link']")
    private List<WebElement> jobTitleLinks;

    public JobSearchPage(WebDriver driver) {
        super(driver);
    }

    public void selectLocation(String location) {
        WebElement current = firstVisible(locationValues);
        if (!current.getText().trim().equalsIgnoreCase(location)) {
            click(current, "location dropdown");
            WebElement option = wait.until((ExpectedCondition<WebElement>) d -> locationOptions.stream()
                    .filter(WebElement::isDisplayed)
                    .filter(o -> o.getText().trim().equalsIgnoreCase(location))
                    .findFirst()
                    .orElse(null));
            click(option, "location option '" + location + "'");
        } else {
            log.info("Location '{}' is already selected", location);
        }
    }

    public void enterKeyword(String keyword) {
        WebElement input = firstVisible(keywordInputs);
        if (!keyword.equals(input.getAttribute("value"))) {
            type(input, keyword, "keyword input");
        }
        wait.until((ExpectedCondition<Boolean>) d -> keywordInputs.stream()
                .filter(WebElement::isDisplayed)
                .anyMatch(e -> keyword.equals(e.getAttribute("value"))));
    }

    public void selectRemote() {
        click(firstVisible(remoteLabels), "Remote checkbox label");
        wait.until((ExpectedCondition<Boolean>) d -> remoteCheckbox.isSelected());
        wait.until(ExpectedConditions.urlContains("vacancy_type=remote"));
    }

    public void search() {
        click(firstVisible(searchButtons), "Find button");
        wait.until(ExpectedConditions.urlContains("search="));
    }

    public void openLatestJob() {
        waitForResultsToLoad();
        List<WebElement> visible = jobTitleLinks.stream().filter(WebElement::isDisplayed).toList();
        WebElement latest = visible.get(visible.size() - 1);
        scrollTo(latest, "latest job link");
        click(latest, "latest job link");
        wait.until(ExpectedConditions.urlContains("/vacancy/"));
    }

    private void waitForResultsToLoad() {
        waitForPageLoad();
        int requiredStablePolls = 3;
        int[] state = {-1, 0}; // [previousCount, stablePolls]
        longWait.until((ExpectedCondition<Boolean>) d -> {
            try {
                int count = (int) jobTitleLinks.stream().filter(WebElement::isDisplayed).count();
                if (count > 0 && count == state[0]) {
                    state[1]++;
                } else {
                    state[1] = 0;
                }
                state[0] = count;
                return state[1] >= requiredStablePolls;
            } catch (StaleElementReferenceException e) {
                state[0] = -1;
                state[1] = 0;
                return false;
            }
        });
        log.info("Search results loaded: {} job cards", state[0]);
    }
}