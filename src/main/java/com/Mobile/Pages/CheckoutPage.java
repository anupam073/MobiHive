package com.Mobile.Pages;


import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import com.Mobile.Utilities.WaitUtils;

public class CheckoutPage {

    private AppiumDriver driver;
    private WaitUtils wait;

    private By firstName = By.id("test-First Name");
    private By lastName = By.id("test-Last Name");
    private By postalCode = By.id("test-Zip/Postal Code");

    private By continueButton = By.id("test-CONTINUE");
    private By finishButton = By.id("test-FINISH");

    private By subtotal = By.id("test-Subtotal");
    private By total = By.id("test-Total");

    private By successMessage =
            By.xpath("//*[contains(@text,'Thank you')]");

    public CheckoutPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    public void enterCustomerDetails(
            String first, String last, String zip) {

        wait.enterText(firstName, first);
        wait.enterText(lastName, last);
        wait.enterText(postalCode, zip);
    }

    public void continueCheckout() {
        wait.click(continueButton);
    }

    public String getSubtotal() {
        return wait.visible(subtotal).getText();
    }

    public String getTotal() {
        return wait.visible(total).getText();
    }

    public void finishOrder() {
        wait.click(finishButton);
    }

    public String getSuccessMessage() {
        return wait.visible(successMessage).getText();
    }
}
