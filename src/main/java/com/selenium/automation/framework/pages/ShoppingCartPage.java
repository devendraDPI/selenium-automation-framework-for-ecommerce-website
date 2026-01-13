package com.selenium.automation.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.selenium.automation.framework.base.BasePage;

public class ShoppingCartPage extends BasePage {
    // Constructor
    public ShoppingCartPage(WebDriver driver) {
        super(driver);
    }

    // WebElements, Locators strategies
    @FindBy(id = "cart_checkout1")
    private WebElement checkoutButton;

    // Methods
    public void clickOnCheckout() {
        try {
            log.info("Clicking on Checkout button");
            clickOnElement(checkoutButton);
        } catch (Exception e) {
            log.error("Failed to click on Checkout button", e);
        }
    }
}
