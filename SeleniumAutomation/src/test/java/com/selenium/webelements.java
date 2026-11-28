
package com.selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class webelements {

    public static void main(String[] args) throws InterruptedException {

        // 1. Launch Chrome & Maximize
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // 2. Open Google
        driver.get("https://www.google.com");

        // ==========================================
        // 1. findElement() -> Single Element
        // ==========================================
        // Google search box-ah kandupidichu athula type panrom
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("Selenium WebDriver");
        searchBox.submit();

        Thread.sleep(2000); // Results load aaga 2 sec wait

        // ==========================================
        // 2. findElements() -> Multiple Elements
        // ==========================================
        // Page-la irukkura ella links-aiyum (<a> tag) edukkurom
        List<WebElement> allLinks = driver.findElements(By.tagName("a"));

        // Total ethana links irukku nu count print panrom
        System.out.println("Total links count: " + allLinks.size());

        // First 5 links-oda text-ah mattum print panrom
        for (int i = 0; i < 5 && i < allLinks.size(); i++) {
            String linkText = allLinks.get(i).getText();
            if (!linkText.isEmpty()) {
                System.out.println("Link " + (i + 1) + ": " + linkText);
            }
        }

        // Close browser
        driver.quit();
    }
}