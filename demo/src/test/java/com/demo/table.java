
package com.demo;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class table {

    public static void main(String[] args) {

        WebDriver dr = new ChromeDriver();
        dr.manage().window().maximize();
        dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        dr.get("https://testautomationpractice.blogspot.com/");

        List<WebElement> allRows = dr.findElements(By.xpath("//table[@name='BookTable']//tr"));
        int rowCount = allRows.size();
        System.out.println("Total Rows: " + rowCount);

        List<WebElement> allCols = dr.findElements(By.xpath("//table[@name='BookTable']//tr[1]/th"));
        int colCount = allCols.size();
        System.out.println("Total Columns: " + colCount);

        String specificBook = dr.findElement(By.xpath("//table[@name='BookTable']//tr[5]/td[1]")).getText();
        System.out.println("5th Row Book: " + specificBook);

        System.out.println("\n--- Full Table Data ---");
        for (int r = 2; r <= rowCount; r++) {
            for (int c = 1; c <= colCount; c++) {
                String cellData = dr.findElement(
                    By.xpath("//table[@name='BookTable']//tr[" + r + "]/td[" + c + "]")
                ).getText();
                System.out.print(cellData + "\t");
            }
            System.out.println(); // Next row-ku new line
        }

        System.out.println("\n--- Dynamic Search ---");
        for (int r = 2; r <= rowCount; r++) {
            String bookName = dr.findElement(By.xpath("//table[@name='BookTable']//tr[" + r + "]/td[1]")).getText();
            if (bookName.equals("Master In Selenium")) {
                String author = dr.findElement(By.xpath("//table[@name='BookTable']//tr[" + r + "]/td[2]")).getText();
                String price = dr.findElement(By.xpath("//table[@name='BookTable']//tr[" + r + "]/td[4]")).getText();
                System.out.println("Book: " + bookName + " | Author: " + author + " | Price: " + price);
                break;
            }
        }

        dr.quit();
    }
}