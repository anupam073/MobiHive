package com.Mobile.Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.Mobile.Base.Base;
import com.Mobile.Pages.LoginPage;
import com.Mobile.Pages.ProductsPage;

public class ProductScrollTest extends Base {

    @Test
    public void verifyProductUsingScroll() {

        LoginPage login = new LoginPage(driver);
        ProductsPage products = new ProductsPage(driver);

        login.login(
                "standard_user",
                "secret_sauce");

        Assert.assertTrue(
                products.isProductsPageDisplayed());

        // Scroll to a particular product
        products.scrollToProduct(
                "Sauce Labs Onesie");

        // Verify product
        Assert.assertTrue(
                products.isProductDisplayed(
                        "Sauce Labs Onesie"),
                "Target product not found after scrolling");
    }
}
