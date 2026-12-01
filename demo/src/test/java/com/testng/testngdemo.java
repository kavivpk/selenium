package com.testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class testngdemo {

    WebDriver driver;

    // 1. Runs ONCE before the first @Test in this class
    @BeforeClass
    public void launchBrowser() {
        System.out.println("1. BeforeClass");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    // 2. Runs BEFORE EACH @Test method
    @BeforeMethod
    public void openLoginPage() {
        System.out.println("  2. [@BeforeMethod] Opening Login Page");
        driver.get("https://the-internet.herokuapp.com/login");
    }

    // 3. First Test Case (No main() method needed!)
    @Test
    public void checkPageTitle() {
        System.out.println("    3. [@Test] Checking Page Title");
        String actualTitle = driver.getTitle();
        String expectedTitle = "The Internet";

        // Hard Assertion: Fails the test if actual != expected
        Assert.assertEquals(actualTitle, expectedTitle, "Page title does not match!");
    }

    // 4. Second Test Case
    @Test
    public void verifyValidLogin() {
        System.out.println("    3. [@Test] Testing Valid Login");
        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        WebElement message = driver.findElement(By.id("flash"));
        Assert.assertTrue(message.isDisplayed(), "Success message was not displayed!");
    }

    // 5. Runs AFTER EACH @Test method
    @AfterMethod
    public void testCompletedLog() {
        System.out.println("  4. [@AfterMethod] Single Test Finished\n");
    }

    // 6. Runs ONCE after all @Test methods complete
    @AfterClass
    public void closeBrowser() {
        System.out.println("5. [@AfterClass] Closing Browser");
        if (driver != null) {
            driver.quit();
        }
    }
}