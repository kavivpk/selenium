package com.testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class dataprovider {
    @Test(dataProviderClass=com.testng.datasuply.class ,dataProvider ="logindate")
    public void data(String name,String em,String ph){
       WebDriver dr = new ChromeDriver();
        dr.get("https://testautomationpractice.blogspot.com/");
        dr.findElement(By.id("name")).sendKeys(name);
        dr.findElement(By.id("email")).sendKeys(em);
        dr.findElement(By.id("phone")).sendKeys(ph);

}

}