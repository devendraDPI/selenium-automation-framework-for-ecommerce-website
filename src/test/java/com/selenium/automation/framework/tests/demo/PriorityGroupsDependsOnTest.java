package com.selenium.automation.framework.tests.demo;

import org.slf4j.Logger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.selenium.automation.framework.utils.LogUtil;

public class PriorityGroupsDependsOnTest {
    protected Logger log = LogUtil.getLogger(PriorityGroupsDependsOnTest.class);

    @BeforeMethod
    public void setUp() {
        log.info("setUp");
    }

    @AfterMethod
    public void tearDown() {
        log.info("tearDown");
    }

    @Test(priority = 1, description = "Test 01", groups = { "regression" })
    public void test01() {
        log.info("Running test 01");
    }

    @Test(priority = 1, description = "Test 02", groups = { "regression" }, dependsOnMethods = { "test01" })
    public void test02() {
        log.info("Running test 02");
    }

    @Test(priority = 1, description = "Test 03", groups = { "regression" }, dependsOnMethods = { "test02" })
    public void test03() {
        log.info("Running test 03");
    }

    @Test(priority = 1, description = "Test 04", groups = { "regression" }, dependsOnMethods = { "test03" })
    public void test04() {
        log.info("Running test 04");
    }
}
