package com.selenium.automation.framework.tests.demo;

import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.selenium.automation.framework.base.BaseTest;
import com.selenium.automation.framework.utils.LogUtil;

public class AlertIFrameWindowsTest extends BaseTest {
    // Fields
    protected Logger log = LogUtil.getLogger(AlertIFrameWindowsTest.class);

    @Test(priority = 1, description = "Demo: alert", groups = { "demo" })
    public void testAlertDemo() {
        try {
            log.info("Opening UI Test Automation Playground for demo");
            driver.get("http://uitestingplayground.com/");

            log.info("Locating and clicking on 'click' link");
            WebElement alertsLink = driver.findElement(By.xpath("//a[contains(@href,'alerts')]"));
            alertsLink.click();

            log.info("Locating and clicking on 'Alert' button");
            WebElement alertButton = driver.findElement(By.id("alertButton"));
            alertButton.click();

            log.info("Switching context to alert");
            Alert alert = driver.switchTo().alert();

            String actualTextInAlert = alert.getText();
            String expectedTextInAlert = "Today is a working day.";

            log.info("Accepting the alert");
            alert.accept();

            Assert.assertTrue(actualTextInAlert.contains(expectedTextInAlert));
            log.info("Demo: alert: success");
        } catch (Exception e) {
            log.error("Failed to demonstrate alert demo", e);
        }
    }

    @Test(priority = 2, description = "Demo: IFrame", groups = { "demo" })
    public void testIFrameDemo() {
        try {
            log.info("Opening QA Playground for demo");
            driver.get("https://qaplayground.dev/");

            log.info("Locating and clicking on 'Nested IFrame' link");
            WebElement iframeLink = driver.findElement(By.xpath("//a[@href='/apps/iframe/']"));
            iframeLink.click();

            log.info("Switching context to first level iframe");
            driver.switchTo().frame("frame1");

            log.info("Switching context to second level iframe");
            driver.switchTo().frame("frame2");

            log.info("clicking on 'Click Me' button");
            WebElement clickMeButton = driver.findElement(By.xpath("//a[contains(text(),'Click Me')]"));
            clickMeButton.click();

            boolean isButtonClicked = driver.findElement(By.xpath("//p[contains(text(),'Button Clicked')]"))
                    .isDisplayed();

            log.info("Switching context to default");
            driver.switchTo().defaultContent();

            Assert.assertTrue(isButtonClicked, "Button click confirmation message is not displayed");
            log.info("Demo: IFrame: success");
        } catch (Exception e) {
            log.error("Failed to demonstrate IFrame demo", e);
        }
    }

    @Test(priority = 3, description = "Demo: window handling", groups = { "demo" })
    public void testWindowHandlingDemo() {
        try {
            log.info("Opening QA Playground for demo");
            driver.get("https://qaplayground.dev/");

            log.info("Locating and clicking on 'New Tab' link");
            WebElement newTabLink = driver.findElement(By.xpath("//a[contains(@href,'new-tab')]"));
            newTabLink.click();

            log.info("Clicking on new tab button");
            WebElement openNewTabButton = driver.findElement(By.id("open"));
            openNewTabButton.click();

            log.info("Switching windows");
            String currentWindow = driver.getWindowHandle();
            Set<String> allWindows = driver.getWindowHandles();
            String newWindowPageTitle = null;

            for (String window : allWindows) {
                if (!window.equals(currentWindow)) {
                    driver.switchTo().window(window);
                    newWindowPageTitle = driver.getTitle();
                }
            }

            Assert.assertEquals(newWindowPageTitle, "New Page", "New window page title mismatch");
            log.info("Demo: window handling: success");
        } catch (Exception e) {
            log.error("Failed to demonstrate window handling demo", e);
        }
    }
}
