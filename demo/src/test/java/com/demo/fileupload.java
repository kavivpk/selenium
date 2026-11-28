package com.demo;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


class fileupload{
    public static void main(String[] args) throws InterruptedException,AWTException {
        WebDriver dr = new ChromeDriver();
        dr.get("https://example.com");
        dr.manage().window().maximize();
        dr.navigate().to("https://practice.expandtesting.com/");
        Thread.sleep(2000);
        WebElement ser = dr.findElement(By.id("search-input"));
        ser.sendKeys("file upload");
        Thread.sleep(2000);
        WebElement file= dr.findElement(By.linkText("File Upload"));
        file.click();
        Thread.sleep(2000);
        dr.findElement(By.id("fileInput")).click();
        Thread.sleep(2000);
        // String path="C:\\Users\\Kaviyarasan\\Downloads\\HCL_Hackathon_Guidance_Tips.pdf";
        String path="C:\\Users\\CSE LAB 1\\Downloads\\APIHub_Project_Presentation (1).pptx";
        StringSelection select=new StringSelection(path);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(select,null);
        Robot r=new Robot();
        r.keyPress(KeyEvent.VK_CONTROL);
        r.keyPress(KeyEvent.VK_V);
         r.keyRelease(KeyEvent.VK_CONTROL);
        r.keyRelease(KeyEvent.VK_V);
        Thread.sleep(1000);
        r.keyPress(KeyEvent.VK_ENTER);
        r.keyRelease(KeyEvent.VK_ENTER);
        Thread.sleep(10000);

        dr.quit();

    }
}