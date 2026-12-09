package com.Mobile.Tests;

import com.Mobile.Base.*;
import com.Mobile.Pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginCheckoutTest extends Base {

    @Test
    public void verifySuccessfulCheckout() {

        ProductsPage products = new ProductsPage(driver);
        CartPage cart = new CartPage(driver);
        LoginPage login = new LoginPage(driver);
        CheckoutPage checkout = new CheckoutPage(driver);

        // Step 1: Verify Products page (initial screen)
        Assert.assertTrue(
                products.isProductsPageDisplayed(),
                "Products page not displayed"
        );

        // Step 2: Add product to cart
        products.addProductToCart();

        // Step 3: Open cart
        products.openCart();

        Assert.assertTrue(
                cart.isCartItemDisplayed(),
                "Product not added to cart"
        );

        // Step 4: Proceed to checkout
        cart.clickCheckout();

        // Step 5: Login
        login.login("standard_user", "secret_sauce");

        // Step 6: Enter customer details
        checkout.enterCustomerDetails(
                "Anupam", "Mohanty", "400001"
        );

        checkout.continueCheckout();

        // Step 7: Verify order total
        String subtotal = checkout.getSubtotal();
        String total = checkout.getTotal();

        Assert.assertFalse(subtotal.isEmpty());
        Assert.assertTrue(
                total.contains("$"),
                "Order total is missing"
        );

        // Step 8: Finish order
        checkout.finishOrder();

        // Step 9: Verify success
        Assert.assertTrue(
                checkout.getSuccessMessage().contains("Thank you"),
                "Order completion message not displayed"
        );
    }
}