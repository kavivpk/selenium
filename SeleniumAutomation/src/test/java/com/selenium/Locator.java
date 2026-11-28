package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator {

    public static void main(String[] args)throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/login");
              Thread.sleep(1000);
        // ID Locator
        WebElement name=driver.findElement(By.id("username"));
        name.sendKeys("tomsmith");
   String veri=name.getAttribute("value");
      System.err.println(veri);
        // ID Locator
        driver.findElement(By.id("password"))
              .sendKeys("SuperSecretPassword!");
              Thread.sleep(1000);

        // ClassName Locator
        driver.findElement(By.className("radius")).submit();
   
        // Get page title
        System.out.println(driver.getTitle());
 String message = driver.findElement(By.id("flash")).getText();
        System.out.println(message);
        
    }
}

