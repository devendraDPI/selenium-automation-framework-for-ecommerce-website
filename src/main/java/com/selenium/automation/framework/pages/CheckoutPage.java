package com.selenium.automation.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.selenium.automation.framework.base.BasePage;

public class CheckoutPage extends BasePage {
    // Constructor
    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    // WebElements, Locators strategies
    @FindBy(id = "checkout_btn")
    private WebElement confirmOrderButton;

    @FindBy(xpath = "//h1/span[contains(text(),'Your Order Has Been Processed')]")
    private WebElement orderConfirmMessage;

    // Methods
    public void clickOnConfirmOrder() {
        try {
            log.info("Clicking on Confirm Order button");
            clickOnElement(confirmOrderButton);
        } catch (Exception e) {
            log.error("Failed to click on Confirm Order button", e);
        }
    }

    public boolean isOrderPlaced() {
        try {
            boolean isMessageDisplayed = orderConfirmMessage.isDisplayed();
            log.info("Order placed success message displayed: {}", isMessageDisplayed);
            return isMessageDisplayed;
        } catch (Exception e) {
            log.error("Failed to place order", e);
            return false;
        }
    }
}
