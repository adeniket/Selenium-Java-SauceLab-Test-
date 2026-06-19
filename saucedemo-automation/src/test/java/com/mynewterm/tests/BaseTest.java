package com.mynewterm.tests;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.mynewterm.pages.LoginPage;
import org.openqa.selenium.chrome.ChromeOptions;

public class BaseTest {
    // driver is protected so any test classes can access it
    protected WebDriver driver;
    // initialize the LoginPage object
    protected LoginPage loginPage;


    @BeforeMethod
    public void setUp() {
        // Initiate the the webdriver
        driver = new ChromeDriver();
        // Disable Chrome's password manager and notifications
        Map<String, Object> prefs = new HashMap<>();
    prefs.put("credentials_enable_service", false);
    prefs.put("profile.password_manager_enabled", false);
    ChromeOptions options = new ChromeOptions();
    options.setExperimentalOption("prefs", prefs);
    options.addArguments("--disable-notifications", "--disable-infobars");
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
