package com.mynewterm.tests;

import java.io.File;
//import java.nio.file.Paths;
//import java.util.List;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.Assert;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mynewterm.pages.LoginPage;
import com.mynewterm.utils.LoginDataDto;

// Extend BaseTest to inherit setup and teardown methods
public class LoginTest extends BaseTest{

    private LoginPage loginPage;

    @BeforeMethod
    public void initializePage() {
        // Initialize the LoginPage object before each test
        loginPage = new LoginPage(driver);
    }
    @DataProvider(name = "loginData")
    public Object[][] loginData() throws Exception {
        // Read the JSON file and map it to an array of LoginDataDto objects
        ObjectMapper mapper = new ObjectMapper();
        File jsonFile = new File("src/test/resources/testdata/loginData.json");
        LoginDataDto[] dataArray = mapper.readValue(jsonFile, LoginDataDto[].class);

        Object[][] dataProvider = new Object[dataArray.length][1];
        for (int i = 0; i < dataArray.length; i++) {
            dataProvider[i][0] = dataArray[i];
        }
        return dataProvider;
    }
    @Test(dataProvider = "loginData")
    public void userLogin(LoginDataDto loginData) {
        // Use the loginPage object to perform login actions based on the provided loginData
        
         loginPage.enterUsername(loginData.username);
        loginPage.enterPassword(loginData.password);
        loginPage.clickLoginButton();
        if (loginData.isValidUser) {

            // Assert successful login
            Assert.assertTrue(loginPage.isLoggedIn(), "User should be logged in successfully. Scenario: " + loginData.scenario);
        } else {
            // Assert error message is displayed
            String actualError = loginPage.getErrorMessage();
            Assert.assertEquals(actualError, loginData.expectedError, "Scenario: " + loginData.scenario + " — Error message should match expected. Expected: '" + loginData.expectedError + "' but was: '" + actualError + "'");
        }
       
    }
}

    

    

    
    

    