package com.shopping.beginner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import java.time.Duration;

public class ShoppingTest {

    // Declare the WebDriver variable so all tests can use it
    WebDriver driver;

    // This runs ONCE before all tests start
    @BeforeClass
    public void openBrowser() {
        driver = new ChromeDriver(); // Open Chrome
        driver.manage().window().maximize(); // Make the window full screen
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); // Wait up to 5 seconds if an element is loading
        driver.get("https://www.saucedemo.com/"); // Go to the shopping website
        System.out.println("Step 1: Shopping website opened");
    }

    // Test 1: Check the website title
    @Test(priority = 1)
    public void verifyHomePageTitle() {
        String title = driver.getTitle();
        System.out.println("Page title is: " + title);
        Assert.assertEquals(title, "Swag Labs", "Title does not match!");
    }

    // Test 2: Check that the login box, username, password, and button are visible
    @Test(priority = 2)
    public void verifyLoginElements() {
        boolean isUsernameVisible = driver.findElement(By.id("user-name")).isDisplayed();
        boolean isPasswordVisible = driver.findElement(By.id("password")).isDisplayed();
        boolean isButtonVisible = driver.findElement(By.id("login-button")).isDisplayed();

        Assert.assertTrue(isUsernameVisible, "Username field is missing!");
        Assert.assertTrue(isPasswordVisible, "Password field is missing!");
        Assert.assertTrue(isButtonVisible, "Login button is missing!");
        System.out.println("Step 2: Login fields verified");
    }

    // Test 3: Log in to the website
    @Test(priority = 3)
    public void loginToWebsite() {
        // Type username and password
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");

        // Click the login button
        driver.findElement(By.id("login-button")).click();

        // Check that the URL changed to the inventory (products) page
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("inventory.html"), "Login failed!");
        System.out.println("Step 3: Logged in successfully");
    }

    // Test 4: Add a product to the cart and open the cart
    @Test(priority = 4)
    public void addProductToCart() {
        // Click 'Add to cart' on the Backpack
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();

        // Click the cart icon in the top-right corner
        driver.findElement(By.className("shopping_cart_link")).click();

        // Check that the Backpack is inside the cart
        String productName = driver.findElement(By.className("inventory_item_name")).getText();
        Assert.assertEquals(productName, "Sauce Labs Backpack", "Product not found in cart!");
        System.out.println("Step 4: Added '" + productName + "' to cart");
    }

    // This runs ONCE after all tests finish
    @AfterClass
    public void closeBrowser() {
        if (driver != null) {
            driver.quit(); // Close Chrome completely
            System.out.println("Step 5: Browser closed");
        }
    }
}
