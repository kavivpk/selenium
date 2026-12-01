package demo;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class suite {
    WebDriver driver;
@BeforeSuite
public void beforesuite(){
    System.out.print("before suite");
}
    @BeforeTest 
    public void beforetest() {
            System.out.print("before test");

    }
    @AfterTest
    public void aftertest() {
            System.out.print("after test");
    }

    @AfterSuite 
    public void aftersuite() {
            System.out.print("after suite");
    }
}