package com.selenium.automation.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.selenium.automation.framework.base.BasePage;

public class LoginPage extends BasePage {
    // Constructor
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // WebElements, Locators strategies
    @FindBy(linkText = "Login or register") // Demonstration: linkText (locator strategy)
    private WebElement loginLink;

    @FindBy(id = "loginFrm_loginname") // Demonstration: id (locator strategy)
    private WebElement loginNameTextBox;

    @FindBy(name = "password") // Demonstration: name (locator strategy)
    private WebElement passwordTextBox;

    @FindBy(css = "button[title='Login']") // Demonstration: cssSelector (locator strategy)
    private WebElement loginButton;

    @FindBy(xpath = "//div[contains(@class,'alert-error')]") // Demonstration: xpath (locator strategy)
    private WebElement loginErrorMessage;

    @FindBy(xpath = "//div[contains(text(),'Welcome back')]")
    private WebElement loginUserMessage;

    // Methods
    public void navigateToLoginPage() {
        try {
            log.info("Navigating to Login Page: {}", loginLink);
            clickOnElement(loginLink);
        } catch (Exception e) {
            log.error("Failed to navigate to login page", e);
        }
    }

    public void login(String email, String password) {
        try {
            log.info("Logging in user with email: {}", email);
            enterText(loginNameTextBox, email);
            enterText(passwordTextBox, password);
            clickOnElement(loginButton);
        } catch (Exception e) {
            log.error("Failed to login with email: {}", email, e);
        }
    }

    public String getLoginErrorMessage() {
        return getTextFromElement(loginErrorMessage);
    }

    public boolean isUserLoggedIn() {
        try {
            boolean isMessageDisplayed = false;
            try {
                isMessageDisplayed = loginUserMessage.isDisplayed() || loginErrorMessage.isDisplayed();
            } catch (Exception _) {}
            log.info("Login message displayed: {}", isMessageDisplayed);
            return isMessageDisplayed;
        } catch (Exception e) {
            log.error("Failed to Login user", e);
            return false;
        }
    }
}
