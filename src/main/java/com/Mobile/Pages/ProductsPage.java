package com.Mobile.Pages;
import com.Mobile.Utilities.WaitUtils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;


public class ProductsPage {

    private AppiumDriver driver;
    private WaitUtils wait;

    private By productTitle =
            By.xpath("//*[contains(@text,'Products')]");

    private By addToCart =
            By.id("test-ADD TO CART");

    private By cartButton =
            By.id("test-Cart");

    public ProductsPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    public boolean isProductsPageDisplayed() {
        return wait.isVisible(productTitle);
    }

    public void addProductToCart() {
        wait.click(addToCart);
    }

    public void openCart() {
        wait.click(cartButton);
    }

    // Android scroll interaction
    public void scrollToProduct(String productName) {

        driver.findElement(
            AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                ".scrollIntoView(new UiSelector().text(\"" +
                productName + "\"))"
            )
        );
    }

    public boolean isProductDisplayed(String productName) {
        By product = By.xpath(
            "//*[@text='" + productName + "']");

        return wait.isVisible(product);
    }
}
