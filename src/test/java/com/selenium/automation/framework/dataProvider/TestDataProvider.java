package com.selenium.automation.framework.dataProvider;

import org.testng.annotations.DataProvider;

public class TestDataProvider {
    @DataProvider(name = "loginData")
    public static Object[][] Data() {
        return new Object[][] {
            {"test.user.01", "tesT@User01.26"},
            {"", "tesT@User01.26"},
            {"test.user.01", ""},
            {"", ""},
            {null, "tesT@User01.26"},
            {"test.user.01", null},
            {null, null},
            {"", null},
            {null, ""},
            {"test.user.02", "tesT@User02.26"},
        };
    }
}
