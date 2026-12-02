
package com.testng;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.testng.listener.class)
public class listendemo {
    WebDriver dr=new ChromeDriver();

    @Test(priority = 1)
    public void loginTest() {
        System.out.println("  -> Running Login Test");
        Assert.assertTrue(true); // Pass
    }

    @Test(priority = 2 , retryAnalyzer = com.testng.iretrylisten.class) 
    public void paymentTest() {
        System.out.println("  -> Running Payment Test");
        dr.get("https://testautomatpractice.com/");
        Assert.assertTrue(false); // Intentional Fail
    }

    @Test(priority = 3, dependsOnMethods = {"paymentTest"})
    public void logoutTest() {
        System.out.println("  -> Running Logout Test");
    }
}