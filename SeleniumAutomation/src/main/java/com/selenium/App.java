
package com.selenium;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class App {
    public static void main(String[] args) {

        // Chrome configuration
        // ChromeOptions option = new ChromeOptions();
        // option.setExperimentalOption("detach", true);

        // Launch Chrome
        WebDriver driver = new ChromeDriver();

        // Open Google
        driver.get("https://www.google.com");

        // Maximize browser
        driver.manage().window().maximize();

        // Print page details
        WebElement we=driver.findElement(By.id("ti6dpd"));
        we.sendKeys("HCL hackathon");
        we.submit();
        //   WebElement we=driver.findElement(By.linkText("Gmail"));
        // we.sendKeys("HCL hackathon");
        // we.click();

        System.out.println("Page Title: " + driver.getTitle());
        System.out.println("Current URL: " + driver.getCurrentUrl());
    }
}
