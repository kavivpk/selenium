package com.selenium;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;


public class handle {
    public static void main(String[] args) throws InterruptedException {

        WebDriver dr = new ChromeDriver();
        dr.manage().window().maximize();
        dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // 1. First Tab-la Google open panrom
        dr.get("https://www.google.com");
        String firstTab = dr.getWindowHandle(); // First tab ID save pannikkurom

      
        // 2. Pudhu Tab open panni switch panrom (New Window venum na WindowType.WINDOW kudukkalam)
        dr.switchTo().newWindow(WindowType.TAB);
        dr.get("https://www.google.com");
         dr.switchTo().newWindow(WindowType.WINDOW);
           dr.get("https://www.google.com");
           dr.findElement(By.xpath("//*[@id=\"gb\"]/div[1]/div[1]/a")).click();
    //   dr.switchTo().window(firstTab);

      // Open-la irukkura ella tabs-aiyum List-la edukkurom
List<String> tabs = new ArrayList<>(dr.getWindowHandles());

// Index 0 = Starting (1st) Tab
dr.switchTo().window(tabs.get(0));

// Index 1 = Previous (2nd) Tab
dr.switchTo().window(tabs.get(1));

// Index (tabs.size() - 2) = Just Previous Tab (Always!)
dr.switchTo().window(tabs.get(tabs.size() - 3));
//     WebDriverWait wait = new WebDriverWait(dr, Duration.ofSeconds(10));
// Alert alert = wait.until(ExpectedConditions.alertIsPresent());

// System.out.println("Alert Message: " + alert.getText()); // Popup text edukka
// alert.sendKeys("HCL Automation");                        // Prompt alert-la type panna
// alert.accept();

Thread.sleep(1000);
}
}