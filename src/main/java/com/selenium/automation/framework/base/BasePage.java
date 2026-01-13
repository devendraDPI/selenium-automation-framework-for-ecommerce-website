package com.selenium.automation.framework.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.slf4j.Logger;

import com.selenium.automation.framework.utils.ConfigUtil;
import com.selenium.automation.framework.utils.LogUtil;

import tools.jackson.databind.JsonNode;

public class BasePage {
    // Fields
    protected WebDriver driver;
    protected Logger log;
    JsonNode config = ConfigUtil.getConfig();
    protected String url = config.get("baseUrl").asString();

    // Constructor
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.log = LogUtil.getLogger(this.getClass());
        PageFactory.initElements(new AjaxElementLocatorFactory(driver, 10), this);
    }

    // Methods
    protected void clickOnElement(WebElement element) {
        log.info("Clicking on element: {}", element);
        element.click(); // Demonstration: click() method
    }

    protected void enterText(WebElement element, String text) {
        log.info("Typing '{}' into element: {}", text, element);
        element.sendKeys(text); // Demonstration: sendKeys() method
    }

    protected String getTextFromElement(WebElement element) {
        log.info("Getting text from element: {}", element);
        return element.getText(); // Demonstration: getText() method
    }

    protected String getAttributeFromElement(WebElement element, String attribute) {
        log.info("Getting attribute '{}' from element: {}", attribute, element);
        return element.getAttribute(attribute); // Demonstration: getAttribute() method
    }
}
