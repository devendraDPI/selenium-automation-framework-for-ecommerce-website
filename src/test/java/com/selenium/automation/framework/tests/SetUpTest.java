package com.selenium.automation.framework.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.selenium.automation.framework.base.BaseTest;
import com.selenium.automation.framework.pages.HomePage;

public class SetUpTest extends BaseTest {
    @Test(description = "Validate application setup by launching Automation Test Store.", groups = { "smoke" })
    public void verifyHomePageUrl() {
        HomePage homePage = new HomePage(driver);
        homePage.navigateToHomePage();

        String actualUrl = driver.getCurrentUrl();
        String expectedUrl = url;

        Assert.assertEquals(actualUrl, expectedUrl, "Application did not launch correctly. URL mismatch.");
    }
}
