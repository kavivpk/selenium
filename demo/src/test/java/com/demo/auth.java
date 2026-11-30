
package com.demo;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class auth {
    public static void main(String[] args)throws InterruptedException{
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
        // String message = driver.findElement(By.tagName("p")).getText();
        // System.out.println("Login Message: " + message);
        
Thread.sleep(1000);
        String user="admin";
        String pswd="admin";
        String url="https://"+user+":"+pswd+"@the-internet.herokuapp.com/basic_auth";
        driver.get(url);

        Thread.sleep(1000);
        driver.quit();
    }
}