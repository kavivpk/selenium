package com.testng;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class sample {

@Test 
public void run(){
    System.err.println("i am running");
}
@BeforeMethod 
public void bm(){
    System.err.println("before method is running");
}
 @AfterMethod
 public void am(){
    System.out.println("after method is running");
 }

 @BeforeClass
 public void bc(){
    System.err.println("class run on before");
 }
@AfterClass 
 public void ac(){
    System.out.println("class run on after");
 }


}
