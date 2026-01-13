package com.selenium.automation.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.selenium.automation.framework.base.BasePage;

public class ProductDetailsPage extends BasePage {
    // Constructor
    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    // WebElements, Locators strategies
    @FindBy(xpath = "//a[contains(@class,'cart')]")
    private WebElement addToCartButton;

    // Methods
    public void addProductToCart() {
        try {
            log.info("Adding product to cart");
            clickOnElement(addToCartButton);
        } catch (Exception e) {
            log.error("Failed to add product to cart", e);
        }
    }
}
