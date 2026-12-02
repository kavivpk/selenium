package com.testng;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class listener implements ITestListener {
    public void onTestStart(ITestResult res){
System.out.println("the test is start"+res.getName());
    }
    public void onTestSuccess(ITestResult res){
        System.out.println("test is success"+res.getName());

    }
    public void onTestFailure(ITestResult res){
        System.out.println("test is failure"+res.getName());
    }
    public void onTestSkip(ITestResult res){
        System.out.println("test is skipped"+res.getName());
    }
    
}
