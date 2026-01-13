package com.selenium.automation.framework.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.selenium.automation.framework.base.BaseTest;
import com.selenium.automation.framework.pages.HomePage;
import com.selenium.automation.framework.pages.LoginPage;
import com.selenium.automation.framework.pages.RegisterPage;

public class LogoutFlowTest extends BaseTest {
    @Test(description = "Verify user is able to logout", groups = "logoutFlow")
    public void verifyUserLogout() {
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        homePage.navigateToHomePage();
        loginPage.navigateToLoginPage();
        loginPage.login(RegisterPage.getGeneratedLoginName(), "tesT@User01.26");
        Assert.assertTrue(loginPage.isUserLoggedIn());
        homePage.logout();
        Assert.assertTrue(homePage.isUserLoggedOut());
    }
}
