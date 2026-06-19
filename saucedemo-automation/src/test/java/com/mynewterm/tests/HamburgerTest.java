package com.mynewterm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.mynewterm.pages.HamburgerPage;
import com.mynewterm.pages.LoginPage;
import com.mynewterm.pages.ProductPage;

public class HamburgerTest  extends BaseTest {

    //initialize the HamburgerPage object
    private HamburgerPage hamburgerPage;
    //initialize the LoginPage object
    private LoginPage loginPage;
    private ProductPage productPage;


    @BeforeMethod
    public void initializePage() {
        hamburgerPage = new HamburgerPage(driver);
        loginPage = new LoginPage(driver);
        productPage = new ProductPage(driver);
    }

    // login with valid credentials before each test
    @BeforeMethod
    public void loginBeforeTest() {
        performValidLogin();
    }
    @Test
    public void testHamburgerMenuNavigation() {
        // Open the hamburger menu
        hamburgerPage.openHamburgerMenu();

        // Verify that the "All Items" link is visible
       Assert.assertTrue(hamburgerPage.isAllItemsLinkVisible(), "All Items link should be visible in the hamburger menu.");    
         // Verify that the "Reset App State" link is visible
         Assert.assertTrue(hamburgerPage.isResetAppStateLinkVisible(), "Reset App State link should be visible in the hamburger menu.");
         // Verify that the "About" link is visible
         Assert.assertTrue(hamburgerPage.isAboutLinkVisible(), "About link should be visible in the hamburger menu.");
         // Verify that the "Logout" link is visible
         Assert.assertTrue(hamburgerPage.isLogoutLinkVisible(), "Logout link should be visible in the hamburger menu.");
    }

    @Test
    //Test to verify that clicking an empty space closes the open hamburger menu 
    public void testHamburgerMenuClosesOnClickOutside() {
        // Open the hamburger menu
        hamburgerPage.openHamburgerMenu();

        // Click outside the hamburger menu to close it
        hamburgerPage.clickOutsideHamburgerMenu();

        // Verify that the hamburger menu is closed
        Assert.assertFalse(hamburgerPage.isResetAppStateLinkVisible(), "Hamburger menu should be closed after clicking outside.");
    }
    @Test
    //Test to verify that ResetApp State link resets the application state
    public void testResetAppState() {

        // Perform some actions that change the application state by adding one or two products to the cart.
        productPage.addItemToCartByIndex(0); // Add the first product to the cart
       // productPage.addItemToCartByIndex(3); // Add the second product to the cart
        // Verify that the items are added to the cart
      Assert.assertEquals(productPage.getCartItemCount(), 1, "Expected 1 items in the cart.");

        // Open the hamburger menu
        hamburgerPage.openHamburgerMenu();

        // Click the "Reset App State" link
        hamburgerPage.clickResetAppStateLink();

        // Verify that the application state is reset
        Assert.assertEquals(productPage.getCartItemCount(), 0, "Expected 0 items in the cart after resetting app state.");
    }
















    
}
