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
        productPage.addItemToCartByIndex(0);
        productPage.clickCartIcon();
         // verify you are on cart page
        //  String currentUrl = driver.getCurrentUrl();
        //  Assert.assertEquals(currentUrl, "https://www.saucedemo.com/cart.html", "User should be redirected to the cart page after adding clicking cart icon.");
         // Verify that the cart icon displays '1'
        // String cartIconValueBeforeRemove = cartPage.getCartIconValue();
        // Assert.assertEquals(cartIconValueBeforeRemove, "1", "Cart icon should display '1' after adding a product item.");

        // // Remove the product item from the cart
        // productPage.removeFromCartByIndex(0);

        // // Verify that the cart icon is empty or displays '0'
        // String cartIconValueAfterRemove = productPage.getCartIconValue();
        // Assert.assertEquals(cartIconValueAfterRemove, "0", "Cart icon should be empty or display '0' after removing the product item.");

        // // Verify that the "Remove" button changes back to "Add to Cart"
        // Assert.assertFalse(productPage.isRemoveButtonVisible(), "Remove button should not be visible after removing the item.");
    }

}
