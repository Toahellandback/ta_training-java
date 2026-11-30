package com.epam.training.andrei_timofeev.pom.pages;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;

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
        PageFactory.initElements(driver, this);
    }

    public void selectLocation(String location) {
        WebElement current = firstVisible(locationValues);
        if (!current.getText().trim().equalsIgnoreCase(location)) {
            current.click();
            WebElement option = wait.until((ExpectedCondition<WebElement>) d -> locationOptions.stream()
                    .filter(WebElement::isDisplayed)
                    .filter(o -> o.getText().trim().equalsIgnoreCase(location))
                    .findFirst()
                    .orElse(null));
            option.click();
        }
    }

    public void enterKeyword(String keyword) {
        WebElement input = firstVisible(keywordInputs);
        if (!keyword.equals(input.getAttribute("value"))) {
            input.clear();
            input.sendKeys(keyword);
        }
        wait.until((ExpectedCondition<Boolean>) d -> keywordInputs.stream()
                .filter(WebElement::isDisplayed)
                .anyMatch(e -> keyword.equals(e.getAttribute("value"))));
    }

    public void selectRemote() {
        click(firstVisible(remoteLabels));
        wait.until((ExpectedCondition<Boolean>) d -> remoteCheckbox.isSelected());
        wait.until(ExpectedConditions.urlContains("vacancy_type=remote"));
    }

    public void search() {
        click(firstVisible(searchButtons));
        wait.until(ExpectedConditions.urlContains("search="));
    }

    public void openLatestJob() {
        firstVisible(jobTitleLinks);
        List<WebElement> visible = jobTitleLinks.stream().filter(WebElement::isDisplayed).toList();
        WebElement latest = visible.get(visible.size() - 1);
        actions.scrollToElement(latest).perform();
        click(latest);
        wait.until(ExpectedConditions.urlContains("/vacancy/"));
    }
}