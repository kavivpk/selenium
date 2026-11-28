package com.demo;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class dropdown {
    public static void main(String[] args) throws InterruptedException {
        WebDriver dr = new ChromeDriver();
        dr.get("https://www.google.com");
        dr.manage().window().maximize();
        dr.navigate().to("https://demo.automationtesting.in/Register.html");
        Thread.sleep(10000);    

    WebElement op=dr.findElement(By.id("msdd"));
        op.click();
//       dr.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[7]/div/multi-select/div[2]/ul/li[8]/a")).click();
// dr.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[7]/div/multi-select/div[2]/ul/li[13]/a")).click();
// dr.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[7]/div/multi-select/div[2]/ul/li[20]/a")).click();

List<WebElement> li=dr.findElements(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[7]/div/multi-select/div[2]/ul/li/a"));
li.get(6).click();
li.get(8).click();


        
  
        

        // WebElement skill=dr.findElement(By.id("Skills"));
        // Select s=new Select(skill);
        // s.selectByIndex(9);
        // s.selectByValue("Analytics");
        // s.selectByVisibleText("SQL");
        Thread.sleep(3000);

        dr.quit();
        
    }
}
