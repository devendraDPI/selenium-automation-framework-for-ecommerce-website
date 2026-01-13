package com.selenium.automation.framework.dataProvider;

import org.testng.annotations.DataProvider;

import com.selenium.automation.framework.utils.ExcelUtil;

public class ExcelDataProvider {
    @DataProvider(name = "excelLoginData")
    public Object[][] getExcelData() {
        return ExcelUtil.readExcel("src/test/resources/LoginData.xlsx", "loginDataSheet");
    }
}
