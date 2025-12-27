package com.wikipedia.pages;

import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

import java.util.List;

public class MainPage extends BasePage {

    @AndroidFindBy(accessibility = "Search Wikipedia")
    private WebElement searchField;

    @AndroidFindBy(id = "org.wikipedia:id/search_src_text")
    private WebElement searchInput;

    @AndroidFindBy(id = "org.wikipedia:id/search_close_btn")
    private WebElement clearSearchButton;

    @AndroidFindBy(id = "org.wikipedia:id/page_list_item_title")
    private List<WebElement> searchResults;

    @AndroidFindBy(accessibility = "More options")
    private WebElement menuButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Settings']")
    private WebElement settingsMenuItem;

    @AndroidFindBy(id = "org.wikipedia:id/main_toolbar_wordmark")
    private WebElement wikipediaLogo;

    public boolean isMainScreenDisplayed() {
        try {
            return wikipediaLogo.isDisplayed() || searchField.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickSearchField() {
        System.out.println("Clicking search field...");
        click(searchField);
        sleep(200);
    }

    public void searchFor(String query) {
        System.out.println("Searching for: " + query);
        clickSearchField();
        sendKeys(searchInput, query);
        sleep(400);
    }

    public void selectFirstSearchResult() {
        if (!searchResults.isEmpty()) {
            String resultText = searchResults.get(0).getText();
            System.out.println("Selecting first result: " + resultText);
            click(searchResults.get(0));
            sleep(400);
        } else {
            throw new RuntimeException("No search results found");
        }
    }

    public void openSettings() {
        System.out.println("Opening settings...");
        click(menuButton);
        sleep(200);
//        click(settingsMenuItem);
//        sleep(1000);
    }

    public void clearSearch() {
        if (isDisplayed(clearSearchButton)) {
            click(clearSearchButton);
        }
    }

    public int getSearchResultsCount() {
        return searchResults.size();
    }

    public String getFirstResultText() {
        if (!searchResults.isEmpty()) {
            return searchResults.get(0).getText();
        }
        return "";
    }
}