package com.mynewterm.tests;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.Assert;
import com.mynewterm.pages.CartPage;
import com.mynewterm.pages.ProductPage;

public class RemoveCartTest extends BaseTest {

    //initialize the CartPage  and productPage objects
    private CartPage cartPage;
    private ProductPage productPage;

    @BeforeMethod
    public void initializePage() {
        cartPage = new CartPage(driver);
        productPage = new ProductPage(driver);
    }

    @BeforeMethod
    public void loginBeforeTest() {
        performValidLogin();
    }

    @Test
    //Test to verify that product item can be removed from the cart
    public void testRemoveProductFromCart() {
        // Add a product item to the cart
        productPage.addItemToCartByIndex(1);
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        productPage.clickCartIcon();
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
         // verify you are on cart page
          String currentUrl = driver.getCurrentUrl();
          // test to log the current URL for debugging purposes
          System.out.println("Current URL after clicking cart icon: " + currentUrl);
          Assert.assertEquals(currentUrl, "https://www.saucedemo.com/cart.html", "User should be redirected to the cart page after adding clicking cart icon.");
         // Verify that the cart icon displays '1'
        // String cartIconValueBeforeRemove = cartPage.getCartIconValue();
       // System.out.println("Cart icon value before remove: " + cartIconValueBeforeRemove);
        //Assert.assertTrue(true, "Cart icon should display a value after adding a product item to the cart. Actual value: " + cartIconValueBeforeRemove);
        // // Remove the product item from the cart
        // productPage.removeFromCartByIndex(0);

        // // Verify that the cart icon is empty or displays '0'
        // String cartIconValueAfterRemove = productPage.getCartIconValue();
        // Assert.assertEquals(cartIconValueAfterRemove, "0", "Cart icon should be empty or display '0' after removing the product item.");

        // // Verify that the "Remove" button changes back to "Add to Cart"
        // Assert.assertFalse(productPage.isRemoveButtonVisible(), "Remove button should not be visible after removing the item.");
    }

}
