package com.testng;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class parameter {
    @Test 
    @Parameters({"bro","url"})
    public void open(@Optional("fire") String bro,String url) {
        WebDriver dr=null;
        if(bro.equalsIgnoreCase("fire")) dr=new FirefoxDriver();
        else if(bro.equalsIgnoreCase("edge")) dr=new EdgeDriver();
        else if(bro.equalsIgnoreCase("chrome")) dr=new ChromeDriver();

        dr.get(url);
    }
}
