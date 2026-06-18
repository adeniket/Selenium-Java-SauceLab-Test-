package com.mynewterm.pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.By;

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
    private By addToCartButton = By.cssSelector("[data-test='add-to-cart-sauce-labs-backpack']");
    private By removeFromCartButton = By.cssSelector("[data-test='remove-sauce-labs-backpack']");

    //methods
    public String getProductTitle() {
        return driver.findElement(productTitle).getText();
    }
    public void clickAddToCart() {
        driver.findElement(addToCartButton).click();
    }
    public void clickRemoveFromCart() {
        driver.findElement(removeFromCartButton).click();
    }
}
