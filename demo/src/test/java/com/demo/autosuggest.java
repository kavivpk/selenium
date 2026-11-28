package com.demo;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class autosuggest {
    public static void main(String[] args) {
        WebDriver dr=new ChromeDriver();
        dr.navigate().to("https://demo.automationtesting.in/Register.html");
        dr.manage().window().maximize();
        dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    WebElement op=dr.findElement(By.id("msdd"));
        op.click();


List<WebElement> li=dr.findElements(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[7]/div/multi-select/div[2]/ul/li/a"));
// li.get(6).click();
// li.get(8).click();
     
        for(WebElement web:li){
            if(web.getText().equalsIgnoreCase("English"))
            web.click();
            else if( web.getText().equalsIgnoreCase("Urdu"))
            web.click();
        }
    }
}
