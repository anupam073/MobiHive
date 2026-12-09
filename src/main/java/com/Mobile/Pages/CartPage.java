package com.Mobile.Pages;
import com.Mobile.Utilities.WaitUtils;


import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;


public class CartPage {

    private AppiumDriver driver;
    private WaitUtils wait;

    private By checkoutButton =
            By.id("test-CHECKOUT");

    private By cartItem =
            By.id("test-Description");

    public CartPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    public boolean isCartItemDisplayed() {
        return wait.isVisible(cartItem);
    }

    public void clickCheckout() {
        wait.click(checkoutButton);
    }

    public String getCartItemDetails() {
        return wait.visible(cartItem).getText();
    }
}
