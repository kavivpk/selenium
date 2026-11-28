package com.selenium;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class login {
    public static void main(String[] args)throws InterruptedException {
        WebDriver dr=new ChromeDriver();
        dr.get("https://www.google.com");
        // dr.navigate().to("https://practice.expandtesting.com/");
        // dr.navigate().to("https://demo.automationtesting.in/Register.html");
        dr.navigate().to("https://seleniumbase.io/w3schools/radio_buttons");
        dr.manage().window().maximize();
       

        WebElement re=dr.findElement(By.xpath("//*[@id=\"html\"]"));
        
            re.click();

        dr.quit();




        // WebElement we=dr.findElement(By.linkText("Test Login Page"));
        // // WebElement we=dr.findElement(By.xpath("//*[@id=\"examples\"]/div[1]/div[2]/div/div[2]/div/a"));
        // we.click();
        // WebElement name=dr.findElement(By.id("username"));
        // name.sendKeys("dsbyfk");
        // WebElement psd=dr.findElement(By.id("password"));
        // psd.sendKeys("hbszkjdhfk!");
        // WebElement login=dr.findElement(By.id("submit-login"));
        // login.submit();
        // String msg=dr.findElement(By.id("flash")).getText();
        //     System.out.println(msg);


        //     if(msg.equals("You logged into a secure area!")){
        //         System.out.println("login successfull");
        //     }
            
        //     else {
        //         WebElement reg=dr.findElement(By.linkText("here"));
        //         reg.click();
        //         WebElement rname=dr.findElement(By.id("username"));
        // rname.sendKeys("practice");
        // WebElement rpsd=dr.findElement(By.id("password"));
        // rpsd.sendKeys("SuperSecretPassword!");
        // WebElement rcpsd=dr.findElement(By.id("confirmPassword"));
        // rcpsd.sendKeys("SuperSecretPassword!");
        //     }
        //     Thread.sleep(500);
        //     WebElement regis=dr.findElement(By.xpath("//*[@id=\"register\"]/button"));
        // regis.submit();
        
        // String regmsg=dr.findElement(By.id("flash")).getText();
        //     System.out.println(regmsg);
        
      
        //     Thread.sleep(500);


        // dr.quit();
    }
}
