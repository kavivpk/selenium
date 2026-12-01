package com.testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class executioncontrol {
    WebDriver dr=null;
    @BeforeClass 
    public  void driver(){
        dr = new ChromeDriver();
    }
   @BeforeMethod
    public void lanuch(){
        dr.get("https://www.google.com");
    } 

    // 1. PRIORITY: Lower number runs first (1 -> 2 -> 3)
        @Test(priority = 1, groups = {"smoke"}, timeOut = 5000)
    public void login() {
        System.out.println("1. Login Test Executed");
        Assert.assertTrue(true); // Pass
    }

    // 2. DEPENDS ON METHODS: Runs ONLY if 'login' passes
    @Test(priority = 2, dependsOnMethods = {"lanuch"}, groups = {"smoke", "regression"})
    public void searchProduct() {
        System.out.println("2. Search Product Executed (Depended on Login)");
    }

    // 3. INVOCATION COUNT: Repeats this test 3 times automatically
    @Test(priority = 3, invocationCount = 3, groups = {"regression"})
    public void refreshCart() {
        System.out.println("3. Refresh Cart Executed");
    }

    // 4. ENABLED = FALSE: Completely ignored / skipped by TestNG
    @Test(priority = 4, enabled=false)
    public void underDevelopmentFeature() {
        System.out.println("4. This will NEVER print");
    }
    @Test(priority = 5, alwaysRun = true)
    public void finish() {
        dr.quit();
        System.out.println("5. This will complete fully ");
    }
}