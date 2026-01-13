package com.selenium.automation.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.selenium.automation.framework.base.BasePage;
import com.selenium.automation.framework.utils.ActionsUtil;

public class HomePage extends BasePage {
    // Constructor
    public HomePage(WebDriver driver) {
        super(driver);
    }

    // WebElements, Locators strategies
    @FindBy(xpath = "//span[contains(text(),'Account')]//parent::a")
    private WebElement accountLink;

    @FindBy(xpath = "(//a[contains(@href,'logout')])[2]")
    private WebElement logoutLink;

    @FindBy(xpath = "//h1/span[contains(text(),'Account Logout')]")
    private WebElement logoutSuccessMessage;

    @FindBy(id = "filter_keyword")
    private WebElement searchTextBox;

    @FindBy(xpath = "//div[contains(@class,'button-in-search')]")
    private WebElement searchButton;

    // Methods
    public void navigateToHomePage() {
        try {
            log.info("Navigating to Home Page: {}", url);
            driver.get(url);
        } catch (Exception e) {
            log.error("Failed to navigate to home page", e);
        }
    }

    public void logout() {
        try {
            log.info("Logging out user");
            ActionsUtil.hoverOverElement(driver, accountLink);
            clickOnElement(logoutLink);
        } catch (Exception e) {
            log.error("Failed to logout", e);
        }
    }

    public boolean isUserLoggedOut() {
        try {
            boolean isMessageDisplayed = logoutSuccessMessage.isDisplayed();
            log.info("Logout success message displayed: {}", isMessageDisplayed);
            return isMessageDisplayed;
        } catch (Exception e) {
            log.error("Failed to Logout user", e);
            return false;
        }
    }

    public void searchForProduct(String productName) {
        try {
            log.info("Searching for product: {}", productName);
            enterText(searchTextBox, productName);
            clickOnElement(searchButton);
        } catch (Exception e) {
            log.error("Failed to search for product: {}", productName, e);
        }
    }
}
