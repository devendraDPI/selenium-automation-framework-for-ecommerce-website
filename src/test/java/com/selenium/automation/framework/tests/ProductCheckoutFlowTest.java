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

public class ProductCheckoutFlowTest extends BaseTest {
    @Test(description = "Verify user is able to add product to cart and checkout", groups = "productCheckoutFlow")
    public void verifyProductCheckout() {
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        ProductDetailsPage productDetailsPage = new ProductDetailsPage(driver);
        ShoppingCartPage shoppingCartPage = new ShoppingCartPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        homePage.navigateToHomePage();
        loginPage.navigateToLoginPage();
        loginPage.login(RegisterPage.getGeneratedLoginName(), "tesT@User01.26");
        Assert.assertTrue(loginPage.isUserLoggedIn());

        homePage.navigateToHomePage();
        homePage.searchForProduct("The Miracle Morning");
        productDetailsPage.addProductToCart();
        shoppingCartPage.clickOnCheckout();
        checkoutPage.clickOnConfirmOrder();
        Assert.assertTrue(checkoutPage.isOrderPlaced());
    }
}
