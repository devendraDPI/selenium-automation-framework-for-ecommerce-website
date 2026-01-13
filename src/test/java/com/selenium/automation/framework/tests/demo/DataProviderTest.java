package com.selenium.automation.framework.tests.demo;

import org.slf4j.Logger;
import org.testng.annotations.Test;

import com.selenium.automation.framework.dataProvider.TestDataProvider;
import com.selenium.automation.framework.utils.LogUtil;

public class DataProviderTest {
    protected Logger log = LogUtil.getLogger(DataProviderTest.class);

    @Test(dataProvider = "loginData", dataProviderClass = TestDataProvider.class)
    public void multipleLoginTest(String loginName, String password) {
        log.info("Logging application with Login Name: ['{}'], Password: ['{}']", loginName, password);
    }
}
