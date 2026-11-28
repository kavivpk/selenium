package com.demo;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class button {
    public static void main(String[] args) throws InterruptedException {
        WebDriver dr = new ChromeDriver();
        dr.get("https://www.google.com");
        // dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait=new WebDriverWait(dr,Duration.ofSeconds(10));
        dr.manage().window().maximize();
        dr.navigate().to("https://demo.automationtesting.in/Register.html");
    //     // List<WebElement> sb=dr.findElements(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[5]/div/label"));
    //     sb.get(1).click();
    
        WebElement sb = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Male']")));
sb.click();
        
        
        System.out.println("success");
    }
}


// package com.demo;
// import java.time.Duration;
// import org.openqa.selenium.By;
// import org.openqa.selenium.WebDriver;
// import org.openqa.selenium.WebElement;
// import org.openqa.selenium.chrome.ChromeDriver;
// import org.openqa.selenium.interactions.Actions;

// public class button {

//     public static void main(String[] args) throws InterruptedException {

//         WebDriver dr = new ChromeDriver();
//         dr.manage().window().maximize();
// dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//         dr.get("https://demo.automationtesting.in/Register.html");

//         // Male select panna '//input[@value="Male"]' | FeMale select panna '//input[@value="FeMale"]'
//          WebElement sb = dr.findElement(By.xpath("//input[@value='Male']"));
//          new Actions(dr).scrollToElement(sb).scrollByAmount(0, 300).perform();
        
// sb.click();


//         Thread.sleep(3000);
//         System.out.println("success");
        
//         dr.quit();
//     }
// }