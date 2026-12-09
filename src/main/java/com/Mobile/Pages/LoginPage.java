package com.Mobile.Pages;
import com.Mobile.Utilities.WaitUtils;



import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;


public class LoginPage {

    private AppiumDriver driver;
    private WaitUtils wait;

    private By username = By.id("test-Username");
    private By password = By.id("test-Password");
    private By loginButton = By.id("test-LOGIN");
    private By errorMessage = By.xpath(
            "//*[contains(@text,'locked out') or contains(@text,'Sorry')]");

    public LoginPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    public void enterUsername(String user) {
        wait.enterText(username, user);
    }

    public void enterPassword(String pass) {
        wait.enterText(password, pass);
    }

    public void clickLogin() {
        wait.click(loginButton);
    }

    public void login(String user, String pass) {
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
    }

    public String getErrorMessage() {
        return wait.visible(errorMessage).getText();
    }
}
