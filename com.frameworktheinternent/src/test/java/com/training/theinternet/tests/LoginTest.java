package com.training.theinternet.tests;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.training.theinternet.base.BaseTest;
import com.training.theinternet.core.ConfigReader;
import com.training.theinternet.pages.LoginPage;
import com.training.theinternet.pages.SecureAreaPage;
import com.training.theinternet.utils.ExcelReader;

public class LoginTest extends BaseTest {
    private static final Logger logger = LogManager.getLogger(LoginTest.class);

    @DataProvider(name = "LoginData")
    public Object[][] getLoginData() {
        String excelPath = ConfigReader.getProperty("excelPath");
        String sheetName = ConfigReader.getProperty("sheetName");
        return ExcelReader.getSheetData(excelPath, sheetName);
    }

    @Test(dataProvider = "LoginData")
    public void verifyLoginFunctionality(String username, String password,
                                         String expectedResult, String expectedMessage) {
        logger.info("Executing login test with expected result: {}", expectedResult);

        String url = ConfigReader.getProperty("baseUrl");
        LoginPage loginPage = new LoginPage(driver).open(url);

        if (expectedResult.equalsIgnoreCase("valid")) {
            SecureAreaPage secureAreaPage =
                loginPage.loginWithValidCredentials(username, password);

            Assert.assertTrue(secureAreaPage.isUserOnSecureAreaPage(),
                    "User is not on Secure Area page after valid login.");
            Assert.assertTrue(secureAreaPage.getSuccessMessage().contains(expectedMessage),
                    "Expected success message was not displayed.");

            secureAreaPage.clickLogout();
            Assert.assertTrue(driver.getCurrentUrl().contains("/login"),
                    "Logout did not bring user back to login page.");

        } else {
            String actualErrorMessage =
                loginPage.loginWithInvalidCredentials(username, password);

            Assert.assertTrue(actualErrorMessage.contains(expectedMessage),
                    "Expected error message was not displayed.");
        }
    
}
}