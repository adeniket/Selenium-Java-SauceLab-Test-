package com.mynewterm.tests;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.Assert;
import com.mynewterm.pages.ProductPage;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;


public class ProductTest  extends BaseTest {
    //initialize the ProductPage object
    private ProductPage productPage;

    @BeforeMethod
    public void initializePage() {
        productPage = new ProductPage(driver);
    }
    
    @BeforeMethod
    public void loginBeforeTest() {
        performValidLogin();
    }

    @Test
    //Test to verify that product item are displayed in alphabetical order
    public void testProductItemsDisplayedInAlphabeticalOrder() {
        // Verify that the product items are displayed in alphabetical order
        Assert.assertTrue(productPage.areProductItemsInAlphabeticalOrder(), "Product items should be displayed in alphabetical order.");
        
     }
    
    @Test
    //Test to verify when the page is refresh the product item are sorted back to the default order
    public void testProductItemsSortedBackToDefaultOrderOnRefresh() {
        productPage.sortProductsBy("Name (Z to A)");
        // Verify that the product items are displayed in (Z to A)  order
        Assert.assertFalse(productPage.areProductItemsInAlphabeticalOrder(), "Product items should be displayed in (Z to A) order.");
        // Refresh the page
        driver.navigate().refresh();
        // Verify that the product items are sorted back to the default order
        Assert.assertTrue(productPage.areProductItemsInAlphabeticalOrder(), "Product items should be sorted back to the default order after refresh.");
    }
}
        
        

