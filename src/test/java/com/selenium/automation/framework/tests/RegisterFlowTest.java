package com.selenium.automation.framework.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.selenium.automation.framework.base.BaseTest;
import com.selenium.automation.framework.pages.HomePage;
import com.selenium.automation.framework.pages.RegisterPage;

public class RegisterFlowTest extends BaseTest {
    @Test(description = "Verify user is able to register", groups = "registrationFlow")
    public void verifyUserRegistration() {
        HomePage homePage = new HomePage(driver);
        RegisterPage registerPage = new RegisterPage(driver);

        homePage.navigateToHomePage();
        registerPage.navigateToRegisterPage();
        registerPage.enterPersonalDetails("Test", "User01", "test.user01@demo.com");
        registerPage.enterAddressDetails("101 MG Road, Bandra (W)", "India", "400050", "Maharashtra", "Mumbai");
        registerPage.enterLoginDetails("test.user.01", "tesT@User01.26", "tesT@User01.26");
        registerPage.checkPrivacyPolicyCheckBox();
        registerPage.clickOnContinueButton();
        Assert.assertTrue(registerPage.isUserRegistered());
    }
}
