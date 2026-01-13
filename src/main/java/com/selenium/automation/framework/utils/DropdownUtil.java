package com.selenium.automation.framework.utils;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.slf4j.Logger;

public class DropdownUtil {
    private static Logger log = LogUtil.getLogger(DropdownUtil.class);

    public static void selectByValue(WebElement dropdown, String value) {
        try {
            log.info("Selecting value '{}' from dropdown", value);
            new Select(dropdown).selectByValue(value);
        } catch (Exception e) {
            log.error("Failed to select value '{}' from dropdown", value, e);
        }
    }

    public static void selectByVisibleText(WebElement dropdown, String value) {
        try {
            log.info("Selecting value '{}' from dropdown", value);
            new Select(dropdown).selectByVisibleText(value);
        } catch (Exception e) {
            log.error("Failed to select value '{}' from dropdown", value, e);
        }
    }
}
