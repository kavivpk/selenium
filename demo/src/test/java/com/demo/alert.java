package com.demo;
import java.util.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

class alert{
    public static void main(String [] args) throws InterruptedException{
        WebDriver dr = new ChromeDriver();
        dr.get("https://testautomationpractice.blogspot.com/");
        WebElement simple=dr.findElement(By.xpath("//*[@id=\"alertBtn\"]"));
        simple.click();
        Thread.sleep(2000);
        dr.switchTo().alert().accept();

        WebElement confrim=dr.findElement(By.xpath("//*[@id=\"confirmBtn\"]"));
        confrim.click();
        Thread.sleep(2000);
        dr.switchTo().alert().dismiss();

  WebElement prompt=dr.findElement(By.xpath("//*[@id=\"promptBtn\"]"));
        prompt.click();
        Thread.sleep(2000);
        prompt.sendKeys("HCL");
         Thread.sleep(2000);
        dr.switchTo().alert().accept();
    }
}