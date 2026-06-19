package com.mynewterm.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.mynewterm.pages.LoginPage;

public class BaseTest {
    // driver is protected so any test classes can access it
    protected WebDriver driver;
    // initialize the LoginPage object
    protected LoginPage loginPage;


    @BeforeMethod
    public void setUp() {
        // Initiate the the webdriver
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        // initialize the application under test link
        loginPage = new LoginPage(driver);
        driver.get("https://www.saucedemo.com/");
    }

    @AfterMethod
    public void tearDown() {
        //Clean up and close the browser after each test
        if (driver != null) {
        driver.quit();
    }
}

/**
     * Helper method to perform login with valid credentials.
     * Encapsulates credentials so they are not exposed in test code.
     */
    protected void performValidLogin() {
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();
    }
}
