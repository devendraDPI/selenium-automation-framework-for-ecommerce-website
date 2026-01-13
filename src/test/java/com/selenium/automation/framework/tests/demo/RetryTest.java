package com.selenium.automation.framework.tests.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.selenium.automation.framework.base.BaseTest;
import com.selenium.automation.framework.utils.ConfigUtil;
import com.selenium.automation.framework.utils.LogUtil;
import com.selenium.automation.framework.utils.RetryAnalyzerUtil;

import tools.jackson.databind.JsonNode;

public class RetryTest extends BaseTest {
    // Fields
    JsonNode config = ConfigUtil.getConfig();
    protected String demoUrl = config.get("demoUrl1").asString();
    protected Logger log = LogUtil.getLogger(RetryTest.class);

    @BeforeMethod
    public void openWebApplication() {
        try {
            log.info("Opening UI Test Automation Playground for demo");
            driver.get(demoUrl);
        } catch (Exception e) {
            log.error("Failed to open UI Test Automation Playground", e);
        }
    }

    @Test(priority = 1, description = "Demo: retry logic", groups = { "demo" }, retryAnalyzer = RetryAnalyzerUtil.class)
    public void testRetryLogicDemo() {
        log.info("Locating and clicking on non existing element");
        WebElement dummyLink = driver.findElement(By.xpath("//a[contains(@href,'dummy')]"));
        dummyLink.click();

        Assert.assertTrue(dummyLink.isDisplayed(), "Failed to demonstrate retry logic demo (On purpose failed)");
        log.info("Demo: retry logic: success");
    }
}
