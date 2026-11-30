package com.epam.training.andrei_timofeev.pom.pages;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;

public class InsightsPage extends BasePage {

    private static final String CAROUSEL =
            "//div[contains(@class,'slider-ui-23')][.//*[normalize-space()='FEATURED STORIES']]";
    private static final String ACTIVE_SLIDE =
            CAROUSEL + "//div[contains(@class,'owl-item') and contains(@class,'active')]";

    @FindBy(xpath = CAROUSEL + "//button[contains(@class,'slider__right-arrow')]")
    private List<WebElement> nextButtons;

    @FindBy(xpath = ACTIVE_SLIDE + "//span[contains(@class,'font-size-44')]")
    private List<WebElement> activeTitles;

    @FindBy(xpath = ACTIVE_SLIDE + "//a[contains(@class,'slider-cta-link')]")
    private List<WebElement> readMoreLinks;

    public InsightsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void showNextSlides(int times) {
        for (int i = 0; i < times; i++) {
            WebElement next = firstVisible(nextButtons);
            String before = activeArticleTitle();
            actions.moveToElement(next).click().perform();
            wait.until((ExpectedCondition<Boolean>) d -> {
                String now = currentTitle();
                return !now.isEmpty() && !now.equals(before);
            });
        }
    }

    public String activeArticleTitle() {
        return firstVisible(activeTitles).getText().trim();
    }

    public void openActiveArticle() {
        String urlBefore = driver.getCurrentUrl();
        Set<String> handlesBefore = new HashSet<>(driver.getWindowHandles());
        click(firstVisible(readMoreLinks));
        wait.until((ExpectedCondition<Boolean>) d ->
                d.getWindowHandles().size() > handlesBefore.size() || !urlBefore.equals(d.getCurrentUrl()));
        Set<String> opened = new HashSet<>(driver.getWindowHandles());
        opened.removeAll(handlesBefore);
        if (!opened.isEmpty()) {
            driver.switchTo().window(opened.iterator().next());
        }
    }

    private String currentTitle() {
        return activeTitles.stream()
                .filter(WebElement::isDisplayed)
                .map(e -> e.getText().trim())
                .findFirst()
                .orElse("");
    }
}