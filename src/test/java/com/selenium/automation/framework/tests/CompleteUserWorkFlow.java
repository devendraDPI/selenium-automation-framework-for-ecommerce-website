package com.selenium.automation.framework.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.selenium.automation.framework.base.BaseTest;
import com.selenium.automation.framework.pages.CheckoutPage;
import com.selenium.automation.framework.pages.HomePage;
import com.selenium.automation.framework.pages.LoginPage;
import com.selenium.automation.framework.pages.ProductDetailsPage;
import com.selenium.automation.framework.pages.RegisterPage;
import com.selenium.automation.framework.pages.ShoppingCartPage;
import com.selenium.automation.framework.utils.ScreenShotUtil;

public class CompleteUserWorkFlow extends BaseTest {
    HomePage homePage;
    RegisterPage registerPage;
    LoginPage loginPage;
    ProductDetailsPage productDetailsPage;
    ShoppingCartPage shoppingCartPage;
    CheckoutPage checkoutPage;

    @Test(priority = 1, description = "Verify user is able to register", groups = { "completeUserWorkFlow",
            "regression" })
    public void registerFlow() {
        try {
            homePage = new HomePage(driver);
            registerPage = new RegisterPage(driver);

            homePage.navigateToHomePage();
            registerPage.navigateToRegisterPage();
            registerPage.enterPersonalDetails("Test", "User01", "test.user01@demo.com");
            registerPage.enterAddressDetails("101 MG Road, Bandra (W)", "India", "400050", "Maharashtra", "Mumbai");
            registerPage.enterLoginDetails("test.user.01", "tesT@User01.26", "tesT@User01.26");
            registerPage.checkPrivacyPolicyCheckBox();
            registerPage.clickOnContinueButton();
            Assert.assertTrue(registerPage.isUserRegistered(), "Failed to register user");
            homePage.logout();
            Assert.assertTrue(homePage.isUserLoggedOut());
        } catch (Exception e) {
            ScreenShotUtil.captureScreenshot(driver, "registerFlow");
            Assert.fail("Failed to register user", e);
        }
    }

    @Test(priority = 2, description = "Verify user is able to login", dependsOnMethods = { "registerFlow" }, groups = {
            "completeUserWorkFlow", "regression" })
    public void loginFlow() {
        try {
            homePage = new HomePage(driver);
            loginPage = new LoginPage(driver);

            homePage.navigateToHomePage();
            loginPage.navigateToLoginPage();
            loginPage.login(RegisterPage.getGeneratedLoginName(), "tesT@User01.26");
            Assert.assertTrue(loginPage.isUserLoggedIn(), "Failed to login user");
        } catch (Exception e) {
            ScreenShotUtil.captureScreenshot(driver, "loginFlow");
            Assert.fail("Failed to login user", e);
        }
    }

    @Test(priority = 3, description = "Verify user is able to add product to cart and checkout", dependsOnMethods = {
            "loginFlow" }, groups = { "completeUserWorkFlow", "regression" })
    public void addProductAndCheckoutFlow() {
        try {
            homePage = new HomePage(driver);
            productDetailsPage = new ProductDetailsPage(driver);
            shoppingCartPage = new ShoppingCartPage(driver);
            checkoutPage = new CheckoutPage(driver);

            homePage.navigateToHomePage();
            homePage.searchForProduct("The Miracle Morning");
            productDetailsPage.addProductToCart();
            shoppingCartPage.clickOnCheckout();
            checkoutPage.clickOnConfirmOrder();
            Assert.assertTrue(checkoutPage.isOrderPlaced(), "Failed to add product to cart and checkout");
        } catch (Exception e) {
            ScreenShotUtil.captureScreenshot(driver, "addProductAndCheckoutFlow");
            Assert.fail("Failed to add product to cart and checkout", e);
        }
    }

    @Test(priority = 4, description = "Verify user is able to logout", dependsOnMethods = { "loginFlow" }, groups = {
            "completeUserWorkFlow", "regression" })
    public void logoutFlow() {
        try {
            homePage = new HomePage(driver);

            homePage.navigateToHomePage();
            homePage.logout();
            Assert.assertTrue(homePage.isUserLoggedOut(), "Failed to logout user");
        } catch (Exception e) {
            ScreenShotUtil.captureScreenshot(driver, "logoutFlow");
            Assert.fail("Failed to logout user", e);
        }
    }
}
