package com.epam.training.andrei_timofeev.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class HomePage extends BasePage {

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
    }

    public void open() {
        openPath("/");
        waitForPageLoad();
    }

    public void openCareers() {
        click(firstVisible(careersLinks), "Careers link");
        wait.until(ExpectedConditions.urlContains("/careers"));
    }

    public void startSearch() {
        click(firstVisible(startSearchLinks), "Start your search link");
        wait.until(ExpectedConditions.urlContains("careers.epam.com"));
        waitForPageLoad();
    }

    public void openInsights() {
        click(insightsLink, "Insights link");
        wait.until(ExpectedConditions.urlContains("/insights"));
        waitForPageLoad();
    }

    public void scrollToFooter() {
        scrollTo(codeOfConductLink, "Code of Conduct link");
    }

    public void clickCodeOfConductLink() {
        click(codeOfConductLink, "Code of Conduct link");
    }
}