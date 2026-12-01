package com.testng;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class suite {
    
@BeforeSuite
public void beforesuite(){
    System.out.print("before suite");
}
    @BeforeTest 
    public void beforetest() {
            System.out.print("before test");

    }
    @AfterTest
    public void aftertest() {
            System.out.print("after test");
    }

    @AfterSuite 
    public void aftersuite() {
            System.out.print("after suite");
    }
}