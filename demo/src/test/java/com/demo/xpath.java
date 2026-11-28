package com.demo;
import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath {
    public static void main(String[] args)throws InterruptedException {
        WebDriver dr=new ChromeDriver();
        dr.get("https://testautomationpractice.blogspot.com/");
        dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        dr.findElement(By.xpath("//input[@id='name']")).sendKeys("kavi");

    }
}
