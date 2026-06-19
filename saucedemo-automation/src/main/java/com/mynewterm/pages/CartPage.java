package com.mynewterm.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public CartPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
    }

    // Locators
    private By cartItem = By.className("cart_item");
    private By checkoutButton = By.id("checkout");
    private By continueShoppingButton = By.id("continue-shopping");
    private By removeButton = By.xpath("//button[text()='Remove']");
    private By cartIconValue = By.className("shopping_cart_badge");


    // Methods
    public int getCartItemCount() {
        return driver.findElements(cartItem).size();
    }

    public boolean isCartEmpty() {
        return driver.findElements(cartItem).isEmpty();
    }

    public void clickCheckoutButton() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
    }

    public void clickContinueShoppingButton() {
        wait.until(ExpectedConditions.elementToBeClickable(continueShoppingButton)).click();
    }

    public void removeAllItemsFromCart() {
        java.util.List<WebElement> removeButtons = driver.findElements(removeButton);
        for (WebElement button : removeButtons) {
            button.click();
        }
    }
    // Method to get the value displayed on the cart icon
    public String getCartIconValue() {
        try {
            WebElement cartBadgecount = wait.until(ExpectedConditions.visibilityOfElementLocated(cartIconValue));
            return cartBadgecount.getText();
        } catch (org.openqa.selenium.TimeoutException e) {
            return "0"; // Return "0" if the cart badge is not visible
        }
    }
    // Method to check if a product item is present in the cart by index (0-based)
    public boolean isProductInCartByIndex(int index) {
        java.util.List<WebElement> cartItems = driver.findElements(cartItem);
        if (index >= 0 && index < cartItems.size()) {
            return cartItems.get(index).isDisplayed();
        }
        return false;
    }
}
