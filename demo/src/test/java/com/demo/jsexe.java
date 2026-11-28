package com.demo;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class jsexe {
    public static void main(String[] args)throws InterruptedException {
        WebDriver dr=new ChromeDriver();
          dr.get("https://testautomationpractice.blogspot.com/");
          
         
        //   dr.manage().window().maximize();
          dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
                    WebElement name=dr.findElement(By.id("name"));
          JavascriptExecutor exe=(JavascriptExecutor)dr;
           //add values 
          exe.executeScript("arguments[0].value='kavi';",name);

          // scrollBy
                    exe.executeScript("window.scrollBy(0,2000)");
                    Thread.sleep(10000);
                    exe.executeScript("window.scrollBy(0,-2000)");
        //click link 
        WebElement link=dr.findElement(By.linkText("Apple"));
        exe.executeScript("arguments[0].click()",link);

    }
}











// package com.demo;

// import java.time.Duration;

// import org.openqa.selenium.By;
// import org.openqa.selenium.JavascriptExecutor;
// import org.openqa.selenium.WebDriver;
// import org.openqa.selenium.WebElement;
// import org.openqa.selenium.chrome.ChromeDriver;

// public class jsexe {

//     public static void main(String[] args) {
//         WebDriver dr = new ChromeDriver();
//         dr.manage().window().maximize();
//         dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

//         dr.get("https://testautomationpractice.blogspot.com/");

//         WebElement name = dr.findElement(By.id("name"));

//         JavascriptExecutor exe = (JavascriptExecutor) dr;
//         // Fix: .values() badhila .value='...' use pannanum
//         exe.executeScript("arguments[0].value='kavi';", name);
//     }
// }