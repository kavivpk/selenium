package com.testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class sample {
   WebDriver dr=null;

@Test 
public void run(){
    System.err.println("i am running");
    dr=new ChromeDriver();

}
@Test 
public void edge(){
   dr=new EdgeDriver();
}

@Test 
public void fire(){
   dr = new FirefoxDriver();
}

// @BeforeMethod 
// public void bm(){
//     System.err.println("before method is running");
// }
//  @AfterMethod
//  public void am(){
//     System.out.println("after method is running");
//  }

//  @BeforeClass
//  public void bc(){
//     System.err.println("class run on before");
//  }
// @AfterClass 
//  public void ac(){
//     System.out.println("class run on after");
//  }


}
