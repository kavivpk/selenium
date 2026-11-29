package com.demo;
import java.time.Duration;

import  org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class action {
    public static void main(String[] args)throws InterruptedException {
        WebDriver dr=new ChromeDriver();
        dr.get("https://testautomationpractice.blogspot.com/");
        dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        JavascriptExecutor js=(JavascriptExecutor)dr;
        js.executeScript("window.scrollBy(0,1000)");
        // js.executeScript("window.scrollBy(0,1000)");
        Actions act=new Actions(dr);
            //drag&drop
        WebElement drag=dr.findElement(By.id("draggable"));
        WebElement drop=dr.findElement(By.id("droppable"));
        act.dragAndDrop(drag,drop).perform();

        //double click
        WebElement click=dr.findElement(By.id("field2"));
        act.doubleClick(click).perform();

        //right click
       // WebElement right=dr.findElement(By.xpath("//*[@id=\"HTML10\"]/div[1]/button"));
      //  act.contextClick(right).perform();

        //keyboard event 

         WebElement key=dr.findElement(By.id("field2"));
        act.click().sendKeys("args").perform();

        act.keyDown(Keys.CONTROL);
        act.sendKeys("a");
        act.keyUp(Keys.CONTROL);
        act.perform();
Thread.sleep(1000);
        act.keyDown(Keys.CONTROL).sendKeys("x").keyUp(Keys.CONTROL).perform();

        //mouse hover
        js.executeScript("window.scrollBy(0,-500)");
        WebElement hover=dr.findElement(By.xpath("//button[@class='dropbtn']"));
        act.moveToElement(hover).perform();

    }
}
