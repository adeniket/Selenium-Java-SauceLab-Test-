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
}
