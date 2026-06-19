package com.mynewterm.tests;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import  com.mynewterm.pages.ProductPage;
import org.testng.Assert;
import com.mynewterm.pages.CartPage;
import com.mynewterm.pages.HamburgerPage;

public class AddCartTest extends BaseTest {
    //initialize the CartPage object
    private CartPage cartPage;
    private ProductPage productPage;
    private HamburgerPage hamburgerPage;

    @BeforeMethod
    public void initializePage() {
        cartPage = new CartPage(driver);
        productPage = new ProductPage(driver);
        hamburgerPage = new HamburgerPage(driver);
    }

    @BeforeMethod
    public void loginBeforeTest() {
        performValidLogin();
    }

    @Test
    //Test to verify that button change to remove and the cart icon display value when product item is added to the cart
    public void testAddToCartButtonChangesToRemoveAndCartIconDisplaysValue() {
        // Add a product item to the cart
        productPage.addToCart();
        //verify that product is added to cart by checking the cart icon value
        String cartIconValue = productPage.getCartIconValue();
        Assert.assertEquals(cartIconValue, "1", "Cart icon should display '1' after adding a product item to the cart.");

         // Verify that the "Add to Cart" button changes to "Remove"
         String buttonText = productPage.getRemoveButtonText();
         Assert.assertEquals(buttonText, "Remove", "Button text should change to 'Remove' after adding to cart.");}



@Test
//Test to verify when user is logout and try accessting the cart page, user is redirected to login page
public void testCartPageAccessAfterLogout() {
    // Add a product item to the cart
    productPage.addToCart();
    // Logout from the application
    hamburgerPage.openHamburgerMenu();
    hamburgerPage.clickLogoutLink();
    // Try to access the cart page
    driver.get("https://www.saucedemo.com/cart.html");
    // Verify that the user is redirected to the login page with an error message Epic sadface: You can only access '/inventory.html' when you are logged in…”
    String currentErrorMsg = loginPage.getErrorMessage();
    Assert.assertTrue(currentErrorMsg.contains("Epic sadface: You can only access"), "Expected error message not found. Actual error message: " + currentErrorMsg);
   // Assert.assertTrue(errorMessage.contains("Epic sadface: You can only access '/inventory.html' when you are logged in…"), "Expected error message not found.");

}
@Test
// Test to verify when user logout and login again the cart product item retains its state
public void testCartStateRetentionAfterLogoutAndLogin() {
    // Add a product item to the cart
    productPage.addToCart();
    // Logout from the application
    hamburgerPage.openHamburgerMenu();
    hamburgerPage.clickLogoutLink();
    // Login again with valid credentials
    performValidLogin();
    // Verify that the cart retains its state and the previously added product item is still in the cart
    String cartIconValue = productPage.getCartIconValue();
    Assert.assertEquals(cartIconValue, "1", "Cart icon should display '1' after logging back in, indicating that the previously added product item is still in the cart.");
}
}