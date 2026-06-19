package com.mynewterm.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;


public class HamburgerPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public HamburgerPage(WebDriver driver) {
        this.driver = driver;
         wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    private By hamburgerMenu = By.id("react-burger-menu-btn");
    private By logoutLink = By.id("logout_sidebar_link");
    private By resetAppStateLink = By.id("reset_sidebar_link");
    private By aboutLink = By.id("about_sidebar_link");
    private By AllItemsLink = By.id("inventory_sidebar_link");
    private By sidebarContainer = By.className("bm-menu");
    private By AppLogo = By.className("app_logo");
    // Methods
    public void openHamburgerMenu() {
        WebElement menuButton = wait.until(ExpectedConditions.elementToBeClickable(hamburgerMenu));
        menuButton.click();
        // Wait for sidebar container to be visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(sidebarContainer));
       
    }
    public void clickLogoutLink() {
        WebElement logoutBtn = wait.until(ExpectedConditions.elementToBeClickable(logoutLink));
        wait.until(ExpectedConditions.elementToBeClickable(logoutBtn));
        logoutBtn.click();
    }
    public boolean isAllItemsLinkVisible() {
        try {
            WebElement menu = wait.until(ExpectedConditions.visibilityOfElementLocated(AllItemsLink));
            return menu.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    public boolean isResetAppStateLinkVisible() {
        try {
            WebElement menu = wait.until(ExpectedConditions.visibilityOfElementLocated(resetAppStateLink));
            return menu.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    public boolean isAboutLinkVisible() {
        try {
            WebElement menu = wait.until(ExpectedConditions.visibilityOfElementLocated(aboutLink));
            return menu.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    public boolean isLogoutLinkVisible() {
        try {
            WebElement menu = wait.until(ExpectedConditions.visibilityOfElementLocated(logoutLink));
            return menu.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    public void clickOutsideHamburgerMenu() {
        WebElement overlay = wait.until(ExpectedConditions.visibilityOfElementLocated(AppLogo));
        overlay.click();
    }
    public void clickResetAppStateLink() {
        WebElement resetAppStateBtn = wait.until(ExpectedConditions.elementToBeClickable(resetAppStateLink));
        
        resetAppStateBtn.click();
    }
    
    

}
