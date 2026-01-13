package com.selenium.automation.framework.tests.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.slf4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.selenium.automation.framework.base.BaseTest;
import com.selenium.automation.framework.utils.ConfigUtil;
import com.selenium.automation.framework.utils.LogUtil;

import tools.jackson.databind.JsonNode;

public class ActionsClassAdvancedInteractionsTest extends BaseTest {
    // Fields
    JsonNode config = ConfigUtil.getConfig();
    protected String demoUrl = config.get("demoUrl2").asString();
    protected Logger log = LogUtil.getLogger(ActionsClassAdvancedInteractionsTest.class);

    @BeforeMethod
    public void openWebApplication() {
        try {
            log.info("Opening QA Playground for demo");
            driver.get(demoUrl);
        } catch (Exception e) {
            log.error("Failed to open QA Playground", e);
        }
    }

    @Test(priority = 1, description = "Demo: hover", groups = { "demo" })
    public void testHoverDemo() {
        try {
            log.info("Locating and clicking on 'Mouse Hover' link");
            WebElement clickLink = driver.findElement(By.xpath("//a[contains(@href,'mouse-hover')]"));
            clickLink.click();

            log.info("Hovering over product image");
            WebElement hoverOverElement = driver.findElement(By.xpath("//img[contains(@src,'spider-man')]"));
            Actions actions = new Actions(driver);
            actions.moveToElement(hoverOverElement).perform();

            log.info("Is price displayed after hover action");
            WebElement priceTag = driver.findElement(By.xpath("//p[contains(@class,'current-price')]"));
            Assert.assertTrue(priceTag.isDisplayed(), "Price is not displayed after hover");
            log.info("Demo: hover: success");
        } catch (Exception e) {
            log.error("Failed to demonstrate hover demo", e);
        }
    }

    @Test(priority = 2, description = "Demo: drag and drop", groups = { "demo" })
    public void testDragAndDropDemo() {
        try {
            log.info("Locating and clicking on 'Mouse Hover' link");
            WebElement clickLink = driver.findElement(By.xpath("//a[contains(@href,'sortable-list')]"));
            clickLink.click();

            log.info("Locating first and second elements in the list");
            WebElement firstElement = driver.findElement(By.xpath("//li[1]/div"));
            WebElement secondElement = driver.findElement(By.xpath("//li[2]/div"));
            String firstElementBeforeDragAndDrop = firstElement.getText();
            String secondElementBeforeDragAndDrop = secondElement.getText();

            log.info("Dragging first element and dropping it over the second element");
            Actions actions = new Actions(driver);
            actions.clickAndHold(firstElement)
                    .moveToElement(secondElement)
                    .release()
                    .perform();

            firstElement = driver.findElement(By.xpath("//li[1]/div"));
            secondElement = driver.findElement(By.xpath("//li[2]/div"));
            String firstElementAfterDragAndDrop = firstElement.getText();
            String secondElementAfterDragAndDrop = secondElement.getText();

            log.info("Verifying that elements have swapped positions");
            Assert.assertEquals(firstElementAfterDragAndDrop, secondElementBeforeDragAndDrop,
                    "First element did not move correctly after drag-and-drop");
            Assert.assertEquals(secondElementAfterDragAndDrop, firstElementBeforeDragAndDrop,
                    "Second element did not move correctly after drag-and-drop");
            log.info("Demo: drag and drop: success");
        } catch (Exception e) {
            log.error("Failed to demonstrate drag and drop method demo", e);
        }
    }

    @Test(priority = 3, description = "Demo: double click", groups = { "demo" })
    public void testDoubleClickDemo() {
        try {
            driver.get("https://www.qafeast.com/demo");

            log.info("Locating and clicking on 'Double Click' label");
            WebElement doubleClickLabel = driver.findElement(By.xpath("//li/label[contains(text(),'Double Click')]"));
            doubleClickLabel.click();

            log.info("Locating and clicking on 'Double Click' label");
            WebElement doubleClickText = driver.findElement(By.xpath("//p[contains(text(),'Double-click this')]"));

            log.info("Double clicking on text");
            Actions actions = new Actions(driver);
            actions.doubleClick(doubleClickText).perform();

            WebElement hiddenText = driver.findElement(By.xpath("(//div[contains(@class,'msgbox')])[2]"));
            Assert.assertEquals(hiddenText.getText(), "Hello World", "Double click message not appeared");
            log.info("Demo: double click: success");
        } catch (Exception e) {
            log.error("Failed to demonstrate double click demo", e);
        }
    }
}
