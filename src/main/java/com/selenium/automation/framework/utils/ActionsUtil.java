package com.selenium.automation.framework.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.slf4j.Logger;

public class ActionsUtil {
    private static Logger log = LogUtil.getLogger(ActionsUtil.class);

    public static void hoverOverElement(WebDriver driver, WebElement element) {
        try {
            log.info("Hover over element: {}", element);
            new Actions(driver).moveToElement(element).perform();
        } catch (Exception e) {
            log.error("Failed to hover over element: {}", element, e);
        }
    }

    public static void hoverOverElementAndClick(WebDriver driver, WebElement element) {
        try {
            log.info("Hover over element: {}", element);
            new Actions(driver).moveToElement(element).click().perform();
        } catch (Exception e) {
            log.error("Failed to hover over element: {}", element, e);
        }
    }

    public static void doubleClickOnElement(WebDriver driver, WebElement element) {
        try {
            log.info("Double click on element: {}", element);
            new Actions(driver).doubleClick(element).perform();
        } catch (Exception e) {
            log.error("Failed to double click on element: {}", element, e);
        }
    }
}
