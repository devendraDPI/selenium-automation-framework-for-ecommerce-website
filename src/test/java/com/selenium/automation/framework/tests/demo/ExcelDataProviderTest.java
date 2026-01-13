package com.selenium.automation.framework.tests.demo;

import org.slf4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.selenium.automation.framework.base.BaseTestTNG;
import com.selenium.automation.framework.dataProvider.ExcelDataProvider;
import com.selenium.automation.framework.pages.HomePage;
import com.selenium.automation.framework.pages.LoginPage;
import com.selenium.automation.framework.utils.ExcelUtil;
import com.selenium.automation.framework.utils.LogUtil;

public class ExcelDataProviderTest extends BaseTestTNG {
    protected Logger log = LogUtil.getLogger(ExcelDataProviderTest.class);

    @Test(dataProvider = "excelLoginData", dataProviderClass = ExcelDataProvider.class)
    public void multipleLoginTest(String loginName, String password, String expected) {
        log.info("Logging application with Login Name: ['{}'], Password: ['{}']", loginName, password);
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        homePage.navigateToHomePage();
        loginPage.navigateToLoginPage();
        loginPage.login(loginName, password);

        boolean success = !driver.getPageSource().contains("Error");

        if (success && expected.equalsIgnoreCase("success")) {
            ExcelUtil.writeResult("src/test/resources/LoginData.xlsx", 1, 3, "PASS");
            Assert.assertTrue(true);
        } else {
            ExcelUtil.writeResult("src/test/resources/LoginData.xlsx", 2, 3, "FAIL");
            Assert.fail("Login validation failed");
        }
    }
}
