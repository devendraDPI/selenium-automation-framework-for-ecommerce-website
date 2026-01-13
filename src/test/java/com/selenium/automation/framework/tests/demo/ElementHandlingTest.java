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

import tools.jackson.databind.JsonNode;

public class ElementHandlingTest extends BaseTest {
    // Fields
    JsonNode config = ConfigUtil.getConfig();
    protected String demoUrl = config.get("demoUrl1").asString();
    protected Logger log = LogUtil.getLogger(ElementHandlingTest.class);

    @BeforeMethod
    public void openWebApplication() {
        try {
            log.info("Opening UI Test Automation Playground for demo");
            driver.get(demoUrl);
        } catch (Exception e) {
            log.error("Failed to open UI Test Automation Playground", e);
        }
    }

    @Test(priority = 1, description = "Demo: click() method", groups = { "demo" })
    public void testClickDemo() {
        try {
            log.info("Locating and clicking on 'click' link");
            WebElement clickLink = driver.findElement(By.xpath("//a[contains(@href,'click')]"));
            clickLink.click();

            log.info("Locating and clicking on 'Button That Ignores DOM Click Event' Button");
            WebElement demoPrimaryButton = driver.findElement(By.xpath("//button[contains(@class,'primary')]"));
            demoPrimaryButton.click();

            log.info("Waiting until the button color changes to green");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10L));
            boolean isDemoSuccessButtonVisible = wait.until(ExpectedConditions.or(
                    ExpectedConditions.invisibilityOf(demoPrimaryButton),
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(@class,'success')]"))));

            Assert.assertTrue(isDemoSuccessButtonVisible, "Failed to demonstrate click() method demo");
            log.info("Demo: click() method: success");
        } catch (Exception e) {
            log.error("Failed to demonstrate click() method demo", e);
        }
    }

    @Test(priority = 2, description = "Demo: sendKeys() method", groups = { "demo" })
    public void testSendKeysDemo() {
        try {
            log.info("Locating and clicking on 'Text input' link");
            WebElement textInputLink = driver.findElement(By.xpath("//a[contains(@href,'textinput')]"));
            textInputLink.click();

            log.info("Locating and typing text message into textbox");
            WebElement inputTextBox = driver.findElement(By.id("newButtonName"));
            inputTextBox.sendKeys("Hello, Devendra!");

            log.info("Locating and clicking on button");
            WebElement dynamicButton = driver.findElement(By.id("updatingButton"));
            dynamicButton.click();

            log.info("Locating and verifying button text changed");
            dynamicButton = driver.findElement(By.id("updatingButton"));

            Assert.assertEquals(dynamicButton.getText(), "Hello, Devendra!",
                    "Failed to demonstrate sendKeys() method demo");
            log.info("Demo: sendKeys() method: success");
        } catch (Exception e) {
            log.error("Failed to demonstrate sendKeys() method demo", e);
        }
    }

    @Test(priority = 3, description = "Demo: getText() method", groups = { "demo" })
    public void testGetTextDemo() {
        try {
            log.info("Locating and clicking on 'Verify Text' link");
            WebElement verifyTextLink = driver.findElement(By.xpath("//a[contains(@href,'verifytext')]"));
            verifyTextLink.click();

            log.info("Locating text message");
            WebElement text = driver.findElement(By.xpath("//h3"));

            String actualText = text.getText();
            String expectedText = "Verify Text";

            Assert.assertEquals(actualText, expectedText, "Failed to demonstrate getText() method demo");
            log.info("Demo: getText() method: success");
        } catch (Exception e) {
            log.error("Failed to demonstrate getText() method demo", e);
        }
    }

    @Test(priority = 4, description = "Demo: getAttribute() method", groups = { "demo" })
    public void testGetAttributeDemo() {
        try {
            log.info("Locating and clicking on 'Class Attribute' link");
            WebElement verifyTextLink = driver.findElement(By.xpath("//a[contains(@href,'classattr')]"));
            verifyTextLink.click();

            log.info("Locating blue button");
            WebElement blueButton = driver.findElement(By.xpath("//button[contains(@class,'primary')]"));
            String buttonClassProperty = blueButton.getAttribute("class");

            Assert.assertTrue(buttonClassProperty.contains("btn-primary btn-test"),
                    "Failed to demonstrate getAttribute() method demo");
            log.info("Demo: getAttribute() method: success");
        } catch (Exception e) {
            log.error("Failed to demonstrate getAttribute() method demo", e);
        }
    }
}
