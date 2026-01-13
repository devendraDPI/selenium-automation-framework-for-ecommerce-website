package com.selenium.automation.framework.tests.demo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.selenium.automation.framework.base.BaseTest;
import com.selenium.automation.framework.utils.ConfigUtil;
import com.selenium.automation.framework.utils.LogUtil;
import com.selenium.automation.framework.utils.ScreenShotUtil;

import tools.jackson.databind.JsonNode;

public class WaitTest extends BaseTest {
    // Fields
    JsonNode config = ConfigUtil.getConfig();
    protected String demoUrl = config.get("demoUrl3").asString();
    protected Logger log = LogUtil.getLogger(WaitTest.class);

    @BeforeMethod
    public void openWebApplication() {
        try {
            log.info("Opening the-internet herokuapp for demo");
            driver.get(demoUrl);
        } catch (Exception e) {
            log.error("Failed to the-internet herokuapp", e);
        }
    }

    @Test(priority = 1, description = "Demo: implicit wait", groups = { "demo" })
    public void testImplicitWaitTest() {
        try {
            log.info("Locating and clicking on 'Example 1' link");
            WebElement example1Link = driver.findElement(By.xpath("//a[contains(@href,'dynamic_loading/1')]"));
            example1Link.click();

            log.info("Applying 5s implicit wait");
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5L));

            log.info("Locating and clicking start button it");
            WebElement startButton = driver.findElement(By.xpath("//div[contains(@id,'start')]/button"));
            startButton.click();

            log.info("Locating text appeared after button click");
            WebElement textMessage = driver.findElement(By.id("finish"));

            ScreenShotUtil.captureScreenshot(driver, "testImplicitWaitTest");
            Assert.assertEquals(textMessage.getText(), "Hello World!", "Element didn't appeared");
            log.info("Demo: implicit wait: success");
        } catch (Exception e) {
            ScreenShotUtil.captureScreenshot(driver, "testImplicitWaitTest");
            log.error("Failed to demonstrate implicit wait demo (On purpose failed)", e);
        }
    }

    @Test(priority = 2, description = "Demo: explicit wait", groups = { "demo" })
    public void testExplicitWaitTest() {
        try {
            log.info("Locating and clicking on 'Example 1' link");
            WebElement example1Link = driver.findElement(By.xpath("//a[contains(@href,'dynamic_loading/1')]"));
            example1Link.click();

            log.info("Locating and clicking start button it");
            WebElement startButton = driver.findElement(By.xpath("//div[contains(@id,'start')]/button"));
            startButton.click();

            log.info("Waiting for element to visible then getting text from it");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10L));

            log.info("Locating text appeared after button click");
            WebElement textMessage = wait
                    .until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@id,'finish')]/h4")));

            Assert.assertEquals(textMessage.getText(), "Hello World!", "Element didn't appeared");
            log.info("Demo: explicit wait: success");
        } catch (Exception e) {
            ScreenShotUtil.captureScreenshot(driver, "testExplicitWaitTest");
            log.error("Failed to demonstrate explicit wait demo (On purpose failed)", e);
        }
    }
}
