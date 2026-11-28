package com.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class fileuploaddemo {
    public static void main(String[] args) throws InterruptedException {
        WebDriver dr = new ChromeDriver();
        dr.manage().window().maximize();
        dr.get("https://the-internet.herokuapp.com/upload");
        Thread.sleep(2000);

        // <input type="file"> element-ah kandupidichu full path sendKeys panna podhum
        WebElement uploadInput = dr.findElement(By.id("file-upload"));
        // uploadInput.sendKeys("C:\\\\Users\\\\Kaviyarasan\\\\Downloads\\\\HCL_Hackathon_Guidance_Tips.pdf");
        uploadInput.sendKeys("C:\\Users\\CSE LAB 1\\Downloads\\APIHub_Project_Presentation (1).pptx");

        // Submit button irundha click pannunga
        dr.findElement(By.id("file-submit")).click();

        Thread.sleep(2000);
        dr.quit();
    }
}