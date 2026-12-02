
package com.testng;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.testng.listener.class)
public class listendemo {

    @Test(priority = 1)
    public void loginTest() {
        System.out.println("  -> Running Login Test");
        Assert.assertTrue(true); // Pass
    }

    @Test(priority = 2)
    public void paymentTest() {
        System.out.println("  -> Running Payment Test");
        Assert.assertTrue(false); // Intentional Fail
    }

    @Test(priority = 3, dependsOnMethods = {"paymentTest"})
    public void logoutTest() {
        System.out.println("  -> Running Logout Test");
    }
}