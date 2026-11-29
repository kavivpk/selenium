package com.demo;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class brokenlink {
    public static void main(String[] args) throws IOException {
        WebDriver dr= new ChromeDriver();
        dr.get("https://testautomationpractice.blogspot.com/");
        dr.manage().window().maximize();
        dr.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
        List<WebElement> links = dr.findElements(By.tagName("a"));
        for (WebElement link : links) {
            String url = link.getAttribute("href");
            // if (url != null && !url.isEmpty()) {
                try {
                    URL linkUrl = new URL(url);
                    HttpURLConnection con=(HttpURLConnection) linkUrl.openConnection();
                    con.setRequestMethod("GET");
                    con.connect();
                    con.setConnectTimeout(5000); // Set a timeout for the connection
                    int res=con.getResponseCode();
                    if (res >= 400){
                        System.out.println(url + " broken link.");
                    } else{
                        System.out.println(url + " valid link.");
                    }
                } catch (IOException e) {
                    System.out.println(url + " broken link.");
                }
            // }
        }
        dr.quit();
    }
}