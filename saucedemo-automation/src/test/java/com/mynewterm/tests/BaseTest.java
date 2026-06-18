package com.mynewterm.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    // driver is protected so any test classes can access it
    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        // Initiate the the webdriver
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        // initialize the application under test link
        driver.get("https://www.saucedemo.com/");
    }

    @AfterMethod
    public void tearDown() {
        //Clean up and close the browser after each test
        if (driver != null) {
        driver.quit();
    }
}
}
