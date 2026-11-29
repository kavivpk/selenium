package com.demo;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class color {
    public static void main(String[] args){
WebDriver dr=new ChromeDriver();
        dr.get("https://testautomationpractice.blogspot.com/");
WebElement color=dr.findElement(By.xpath("//*[@id=\"HTML5\"]/div[1]/button"));
String bgcolor=color.getCssValue("background-color");
String text=color.getCssValue("color");
System.out.println("background color is: "+bgcolor);
System.out.println("text color is: "+text);

}
}
