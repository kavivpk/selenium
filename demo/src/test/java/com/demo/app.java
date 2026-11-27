package com.demo;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class app {
    public static void main(String[] args) throws InterruptedException {
        WebDriver dr = new ChromeDriver();

        // Google open pannum
        dr.get("https://www.google.com");
        dr.manage().window().maximize();

        // Title print pannum
        // System.out.println("Title: " + dr.getTitle());

        // 5 seconds wait pannum (browser-a paaka)
        Thread.sleep(5000);

        //locator 
        By loc=By.tagName("textarea");
        // By loc=By.name("q");
        // WebElement sb=dr.findElement(By.id("ti6dpd"));
        // WebElement sb=dr.findElement(By.className("gLFyf"));
        // WebElement sb=dr.findElement(loc);
        // WebElement sb=dr.findElement(By.xpath("/html/body/div[2]/div[4]/form/div[1]/div/div[1]/div[2]/div[2]/textarea"));
        // WebElement sb=dr.findElement(By.cssSelector("#ti6dpd"));

        WebElement sb=dr.findElement(By.partialLinkText("Gm"));
        sb.click();
       Thread.sleep(5000);

        
        // sb.sendKeys("HCL hackathon process");


        System.out.println("success");
        // Browser close pannum
        dr.quit();
        
    }
}