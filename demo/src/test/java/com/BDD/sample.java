package com.BDD;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class sample {

    WebDriver driver;

    By username = By.id("username");
    By password = By.id("password");
    By loginButton = By.id("login");

    public sample(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUsername(String name) {
        driver.findElement(username).sendKeys(name);
    }

    public void enterPassword(String pass) {
        driver.findElement(password).sendKeys(pass);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }
}