package com.Mobile.Tests;




import com.Mobile.*;
import com.Mobile.Base.Base;
import com.Mobile.Pages.LoginPage;

import org.testng.Assert;
import org.testng.annotations.Test;


public class NegativeLoginTest extends Base {

    @Test
    public void verifyLockedUserLogin() {

        LoginPage login = new LoginPage(driver);

        login.login(
                "locked_out_user",
                "secret_sauce");

        String actualError = login.getErrorMessage();

        String expectedError =
                "Sorry, this user has been locked out.";

        Assert.assertEquals(
                actualError,
                expectedError,
                "Incorrect validation message");
    }
}
