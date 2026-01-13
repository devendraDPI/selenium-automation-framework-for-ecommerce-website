package com.selenium.automation.framework.tests.demo;

import java.util.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v141.log.Log;
import org.openqa.selenium.devtools.v141.network.Network;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.slf4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.selenium.automation.framework.base.BaseTest;
import com.selenium.automation.framework.utils.ConfigUtil;
import com.selenium.automation.framework.utils.LogUtil;

import tools.jackson.databind.JsonNode;

public class SeleniumFeatureTest extends BaseTest {
    // Fields
    JsonNode config = ConfigUtil.getConfig();
    protected String demoUrl = config.get("demoUrl3").asString();
    protected Logger log = LogUtil.getLogger(SeleniumFeatureTest.class);

    @BeforeMethod
    public void openWebApplication() {
        try {
            log.info("Opening the-internet herokuapp for demo");
            driver.get(demoUrl);
        } catch (Exception e) {
            log.error("Failed to open the-internet herokuapp", e);
        }
    }

    @Test(priority = 1, description = "Demo: relative locator", groups = { "demo" })
    public void testRelativeLocatorDemo() {
        try {
            log.info("Locating element");
            WebElement referenceElement = driver.findElement(By.xpath("//a[contains(@href,'dynamic_loading')]"));

            log.info("Locating below element");
            WebElement belowElement = driver.findElement(RelativeLocator.with(By.tagName("a")).below(referenceElement));
            String expectedBelowElementText = "Example 2: Element rendered after the fact";

            Assert.assertEquals(belowElement.getText(), expectedBelowElementText, "Failed to demonstrate relative locator: below");
            log.info("Demo: relative locator: success");
        } catch (Exception e) {
            log.error("Failed to demonstrate relative locator demo", e);
        }
    }


    @Test(priority = 2, description = "Demo: cdp test", groups = { "demo" })
    public void testCDPDemo() {
        try {
            ChromeDriver chromeDriver = (ChromeDriver) driver;
            DevTools devTools = chromeDriver.getDevTools();

            log.info("Creating session");
            devTools.createSession();

            log.info("Enabling log");
            devTools.send(Log.enable());

            log.info("Adding listener");
            devTools.addListener(Log.entryAdded(), logEntry -> log.info("Demo: CDP Console Log: {}", logEntry.getText()));

            log.info("Navigating to url");
            driver.get(demoUrl);
        } catch (Exception e) {
            log.error("Failed to demonstrate cdp demo", e);
        }
    }

    @Test(priority = 3, description = "Demo: block content test", groups = { "demo" })
    public void testBlockContentDemo() {
        try {
            ChromeDriver chromeDriver = (ChromeDriver) driver;
            DevTools devTools = chromeDriver.getDevTools();

            log.info("Creating session");
            devTools.createSession();

            log.info("Enabling network");
            devTools.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));

            log.info("Sending blocked urls");
            devTools.send(Network.setBlockedURLs(List.of("*.png", "*.jpg", "*.jpeg")));

            log.info("Navigating to url");
            driver.get("https://automationteststore.com/");
        } catch (Exception e) {
            log.error("Failed to demonstrate block content demo", e);
        }
    }

    @Test(priority = 4, description = "Demo: monitor network test", groups = { "demo" })
    public void testMonitorNetworkDemo() {
        try {
            ChromeDriver chromeDriver = (ChromeDriver) driver;
            DevTools devTools = chromeDriver.getDevTools();

            log.info("Creating session");
            devTools.createSession();

            log.info("Enabling network");
            devTools.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));

            log.info("Adding listener");
            devTools.addListener(Network.requestWillBeSent(), request -> log.info("Monitor Network: Request URL: {}", request.getRequest().getUrl()));

            log.info("Navigating to url");
            driver.get("https://automationteststore.com/");
        } catch (Exception e) {
            log.error("Failed to demonstrate monitor network demo", e);
        }
    }

    @Test(priority = 5, description = "Demo: multi tab test", groups = { "demo" })
    public void testMultiTabDemo() {
        try {
            log.info("Switching context to new tab");
            driver.switchTo().newWindow(WindowType.TAB);
            log.info("Navigating to url");
            driver.get("https://automationteststore.com/");

            log.info("Switching context to new window");
            driver.switchTo().newWindow(WindowType.WINDOW);
            log.info("Navigating to url");
            driver.get("https://www.google.com");
        } catch (Exception e) {
            log.error("Failed to demonstrate multi tab demo", e);
        }
    }
}
