package com.demo;

import java.time.Duration;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import utils.ConfigReader;

public class log {

    // Create Logger instance for this class
    private static final Logger log = LogManager.getLogger(log.class);

    public static void main(String[] args) {
        log.info("=== Test Execution Started ===");

        WebDriver driver = new ChromeDriver();
        log.info("Chrome browser launched successfully");

        driver.manage().window().maximize();
        int waitTime = Integer.parseInt(ConfigReader.getProperty("implicitWait"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(waitTime));

        String url = ConfigReader.getProperty("url");
        driver.get(url);
        log.info("Navigated to URL: " + url);

        try {
            driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("Kaviyarasu");
            log.info("Entered First Name successfully");
        } catch (Exception e) {
            log.error("Failed to enter First Name: " + e.getMessage());
        }

        driver.quit();
        log.info("=== Browser Closed & Test Finished ===");
    }
}
