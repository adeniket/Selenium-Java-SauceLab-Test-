package com.mynewterm.pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public ProductPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));

    }

    //locators
    private By productTitle = By.className("title");
    private By allAddToCartBtns = By.xpath("//button[text()='Add to cart']");
    private By allRemoveFromCartButton = By.xpath("//button[text()='Remove']");
    private By cartBadge = By.className("shopping_cart_badge");
    private By cartIcon = By.className("shopping_cart_link");
    private By allProductContainers = By.className("inventory_item");
    private By productSortDropdown = By.className("product_sort_container");
    private By addToCartButton = By.id("add-to-cart-sauce-labs-backpack");
    private By removeFromCartButton = By.id("remove-sauce-labs-backpack");
    private By cartIconValue = By.className("shopping_cart_badge");

    //methods
    public String getProductTitle() {
        return driver.findElement(productTitle).getText();
    }
    // Method to ensure product items are displayed in alphabetical order
    public boolean areProductItemsInAlphabeticalOrder() {
        java.util.List<WebElement> productElements = driver.findElements(allProductContainers);
        java.util.List<String> productTitles = new java.util.ArrayList<>();
        for (WebElement productElement : productElements) {
            productTitles.add(productElement.findElement(By.className("inventory_item_name")).getText());
        }
        java.util.List<String> sortedTitles = new java.util.ArrayList<>(productTitles);
        java.util.Collections.sort(sortedTitles);
        return productTitles.equals(sortedTitles);
    }
     // Method to click the "Add to Cart" button for any productitem by index (0-based)
    public void addItemToCartByIndex(int index) {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(allAddToCartBtns));
        java.util.List<WebElement> addToCartBtns = driver.findElements(allAddToCartBtns);
        if (index >= 0 && index < addToCartBtns.size()) {
            try {
            Thread.sleep(1000); // Wait for 1 second
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
            addToCartBtns.get(index).click();
        }
        //method to click the "Remove" button for any productitem by index (0-based)
    }
    public void removeFromCartByIndex(int index) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(allRemoveFromCartButton));
        java.util.List<WebElement> removeFromCartButtons = driver.findElements(allRemoveFromCartButton);
        if (index >= 0 && index < removeFromCartButtons.size()) {
            try {
            Thread.sleep(1000); // Wait for 1 second
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
            removeFromCartButtons.get(index).click();
        }
    }
    // Method to get the number of items in the cart
    public int getCartItemCount() {
        try {
            WebElement badge = wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge));
            return Integer.parseInt(badge.getText());
        } catch (Exception e) {
            return driver.findElements(allRemoveFromCartButton).size();
        }
    }
    // Method to sort the products by a given option (e.g., "Name (A to Z)", "Name (Z to A)", "Price (low to high)", "Price (high to low)")
    public void sortProductsBy(String option) {
        WebElement sortDropdown = wait.until(ExpectedConditions.elementToBeClickable(productSortDropdown));
        sortDropdown.click();
        WebElement optionElement = driver.findElement(By.xpath("//option[text()='" + option + "']"));
        optionElement.click();
    }
    // Method to click the "Add to Cart" button for the first product item
    public void addToCart() {
        WebElement addToCartBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(addToCartButton));
        try {
            Thread.sleep(1000); // Wait for 1 second
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();
    }
    //Method to verify that the "Add to Cart" button changes to "Remove" after adding a product item to the cart
    public boolean isRemoveButtonVisible() {
        try {
            WebElement removeBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(removeFromCartButton));
            return removeBtn.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }


        // method to get the text of the "Remove" button for the first product item
        public String getRemoveButtonText() {
            WebElement removeBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(removeFromCartButton));
            return removeBtn.getText();
        }
        // method to get the value displayed on the cart icon
        public String getCartIconValue() {
            try {
                WebElement cartBadgeElement = wait.until(ExpectedConditions.visibilityOfElementLocated(cartIconValue));
                return cartBadgeElement.getText();
            } catch (Exception e) {
                return "0"; // Return "0" if the cart badge is not visible
            }
        }
        // method to click the cart icon to navigate to the cart page
        public void clickCartIcon() {
            WebElement cartIconElement = wait.until(ExpectedConditions.elementToBeClickable(cartIcon));
            cartIconElement.click();
        }
    
}
