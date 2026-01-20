package com.tests.ui;

import com.aventstack.extentreports.Status;
import com.framework.pages.LoginPage;
import com.framework.pages.ProductsPage;
import com.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * UI Test Suite demonstrating Page Object Model
 */
public class LoginTest extends BaseTest {

    @Test(description = "Verify successful login with valid credentials")
    public void testSuccessfulLogin() {
        extentTest.log(Status.INFO, "Opening login page");
        LoginPage loginPage = new LoginPage();
        loginPage.open();

        extentTest.log(Status.INFO, "Entering credentials");
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");

        extentTest.log(Status.INFO, "Clicking login button");
        ProductsPage productsPage = loginPage.clickLogin();

        extentTest.log(Status.INFO, "Verifying successful login");
        Assert.assertTrue(productsPage.isPageDisplayed(), "Products page should be displayed");
        Assert.assertEquals(productsPage.getPageTitleText(), "Products", "Page title should be 'Products'");
        Assert.assertTrue(productsPage.getProductCount() > 0, "Products should be displayed");

        extentTest.log(Status.PASS, "Login successful and products page verified");
    }

    @Test(description = "Verify login fails with invalid credentials")
    public void testFailedLogin() {
        extentTest.log(Status.INFO, "Opening login page");
        LoginPage loginPage = new LoginPage();
        loginPage.open();

        extentTest.log(Status.INFO, "Entering invalid credentials");
        loginPage.enterUsername("invalid_user");
        loginPage.enterPassword("invalid_password");
        loginPage.clickLogin();

        extentTest.log(Status.INFO, "Verifying error message");
        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error message should be displayed");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Username and password do not match"),
                "Error message should indicate invalid credentials");

        extentTest.log(Status.PASS, "Login failed as expected with proper error message");
    }
}
