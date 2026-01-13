package com.selenium.automation.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.selenium.automation.framework.base.BasePage;
import com.selenium.automation.framework.utils.DropdownUtil;

public class RegisterPage extends BasePage {
    // Fields
    private static String generatedEmail;
    private static String generatedLoginName;

    // Constructor
    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    // WebElements, Locators strategies
    @FindBy(linkText = "Login or register")
    private WebElement registerLink;

    @FindBy(xpath = "//button[contains(@title,'Continue')]")
    private WebElement continueToRegisterButton;

    @FindBy(xpath = "(/html/body/div/div[2]/div/div/div/div/form/div/fieldset/div/div/input)[1]") // Demonstration: absolute xpath (locator strategy)
    private WebElement firstNameTextBox;

    @FindBy(xpath = "//input[contains(@name,'lastname')]") // Demonstration: relative xpath (locator strategy)
    private WebElement lastNameTextBox;

    @FindBy(xpath = "//input[contains(@id,'email')]") // Demonstration: attribute based (locator strategy)
    private WebElement emailTextBox;

    @FindBy(xpath = "(//input[contains(@name,'address')])[1]") // Demonstration: index based xpath (locator strategy)
    private WebElement address1TextBox;

    @FindBy(id = "AccountFrm_city")
    private WebElement cityTextBox;

    @FindBy(id = "AccountFrm_zone_id")
    private WebElement stateDropdown;

    @FindBy(id = "AccountFrm_postcode")
    private WebElement zipcodeTextBox;

    @FindBy(id = "AccountFrm_country_id")
    private WebElement countryDropdown;

    @FindBy(id = "AccountFrm_loginname")
    private WebElement loginNameTextBox;

    @FindBy(id = "AccountFrm_password")
    private WebElement passwordTextBox;

    @FindBy(id = "AccountFrm_confirm")
    private WebElement confirmPasswordTextBox;

    @FindBy(xpath = "//input[contains(@id,'AccountFrm_agree')]")
    private WebElement privacyPolicyCheckBox;

    @FindBy(xpath = "//button[contains(@title,'Continue')]")
    private WebElement continueButton;

    @FindBy(xpath = "//h1/span[contains(text(),'Your Account Has Been Created')]")
    private WebElement registerSuccessMessage;

    // Methods
    public void navigateToRegisterPage() {
        try {
            log.info("Navigating to Register Page: {}", registerLink);
            clickOnElement(registerLink);
            clickOnElement(continueToRegisterButton);
        } catch (Exception e) {
            log.error("Failed to navigate to register page", e);
        }
    }

    public void enterPersonalDetails(String firstName, String lastName, String email) {
        try {
            log.info("Entering personal details: First Name [{}], Last Name [{}], E-Mail [{}]", firstName, lastName, email);
            String[] dynamicEmailAndUsername = getDynamicEmailAndUserName(email);
            String dynamicEmail = dynamicEmailAndUsername[0];
            String dynamicLoginName = dynamicEmailAndUsername[1];
            generatedEmail = dynamicEmail;
            generatedLoginName = dynamicLoginName;
            enterText(firstNameTextBox, firstName);
            enterText(lastNameTextBox, lastName);
            enterText(emailTextBox, dynamicEmail);
        } catch (Exception e) {
            log.error("Failed to enter personal details", e);
        }
    }

    public void enterAddressDetails(String address1, String country, String zipcode, String state, String city) {
        try {
            log.info("Entering address details: Address [{}], Country [{}], Zip Code [{}], State [{}], City [{}]", address1, country, zipcode, state, city);
            enterText(address1TextBox, address1);
            DropdownUtil.selectByVisibleText(countryDropdown, country);
            enterText(zipcodeTextBox, zipcode);
            clickOnElement(stateDropdown);
            DropdownUtil.selectByVisibleText(stateDropdown, state);
            enterText(cityTextBox, city);
        } catch (Exception e) {
            log.error("Failed to enter address details", e);
        }
    }

    public void enterLoginDetails(String loginName, String password, String confirmPassword) {
        try {
            log.info("Entering login details for user: {}", loginName);
            enterText(loginNameTextBox, generatedLoginName);
            enterText(passwordTextBox, password);
            enterText(confirmPasswordTextBox, confirmPassword);
        } catch (Exception e) {
            log.error("Failed to enter login details", e);
        }
    }

    public void checkPrivacyPolicyCheckBox() {
        try {
            log.info("Checking Privacy Policy checkbox");
            if (!privacyPolicyCheckBox.isSelected()) {
                clickOnElement(privacyPolicyCheckBox);
            }
        } catch (Exception e) {
            log.error("Failed to check Privacy Policy checkbox", e);
        }
    }

    public void clickOnContinueButton() {
        try {
            log.info("Clicking on Continue button");
            clickOnElement(continueButton);
        } catch (Exception e) {
            log.error("Failed to click on Continue button", e);
        }
    }

    public boolean isUserRegistered() {
        try {
            boolean isMessageDisplayed = registerSuccessMessage.isDisplayed();
            log.info("Register success message displayed: {}", isMessageDisplayed);
            return isMessageDisplayed;
        } catch (Exception e) {
            log.error("Failed to Register user", e);
            return false;
        }
    }

    private String[] getDynamicEmailAndUserName(String email) {
        String[] parts = email.split("@");
        String username = parts[0];
        String domain = parts[1];

        String newUsername = username + System.currentTimeMillis();
        String newEmail = newUsername + "@" + domain;

        return new String[]{newEmail, newUsername};
    }

    public static String getGeneratedEmail() {
        return generatedEmail;
    }

    public static String getGeneratedLoginName() {
        return generatedLoginName;
    }
}
