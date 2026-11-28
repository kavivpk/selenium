package com.demo;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class screenshot {
    public static void main(String[] args)throws IOException ,InterruptedException{
        WebDriver dr=new ChromeDriver();
    dr.get("https://www.google.com");
    Thread.sleep(2000);
    TakesScreenshot screen=(TakesScreenshot) dr;
    File f1=screen.getScreenshotAs(OutputType.FILE);
    File f2=new File("C:\\Users\\CSE LAB 1\\Documents\\Selenium\\demo\\src\\test\\java\\com\\demo\\google.png");
// File f2=new File("C:\\Users\\CSE LAB 1\\Downloads");
    // Files.copy(f1.toPath(),f2);
   Files.copy(f1.toPath(), f2.toPath());



//     WebElement google=dr.findElement(By.name("btnK"));
//     File f1=google.getScreenshotAs(OutputType.FILE);
//     File f2=new File("C:\\Users\\CSE LAB 1\\Desktop\\New Project\\SeleniumAutomation\\src\\test\\java\\com\\selenium\\google.png");
// // File f2=new File("C:\\Users\\CSE LAB 1\\Downloads");
//     // Files.copy(f1.toPath(),f2);
//     // com.google.common.io.Files.copy(f1, f2);
//    Files.copy(f1.toPath(), f2.toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
//    System.out.println("Saved file exists? " + f2.exists());
// System.out.println("Full path: " + f2.getAbsolutePath());



//  TakesScreenshot screen=(TakesScreenshot) dr;
//     String f1=screen.getScreenshotAs(OutputType.BASE64);
//    System.out.println(f1);
   

   dr.quit();

    }
    
}
