package com.epam.training.andrei_timofeev.pom.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;

public class HomePage extends BasePage {
    private static final String URL = "https://www.epam.com/";

    @FindBy(linkText = "Careers")
    private List<WebElement> careersLinks;

    @FindBy(partialLinkText = "START YOUR SEARCH HERE")
    private List<WebElement> startSearchLinks;

    @FindBy(css = "a.top-navigation__item-link[href='/insights']")
    private WebElement insightsLink;

    @FindBy(css = "footer a[href$='Code_of_Ethical_Conduct.pdf']")
    private WebElement codeOfConductLink;

    public HomePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void open() {
        driver.get(URL);
        waitForPageLoad();
    }

    public void openCareers() {
        click(firstVisible(careersLinks));
        wait.until(ExpectedConditions.urlContains("/careers"));
    }

    public void startSearch() {
        click(firstVisible(startSearchLinks));
        wait.until(ExpectedConditions.urlContains("careers.epam.com"));
        waitForPageLoad();
    }

    public void openInsights() {
        click(insightsLink);
        wait.until(ExpectedConditions.urlContains("/insights"));
        waitForPageLoad();
    }

    public void scrollToFooter() {
        wait.until(ExpectedConditions.visibilityOf(codeOfConductLink));
        actions.scrollToElement(unwrap(codeOfConductLink)).perform();
    }

    public void clickCodeOfConductLink() {
        click(codeOfConductLink);
    }


}
