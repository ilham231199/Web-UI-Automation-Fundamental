package com.example.saucedemo;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;

    // Hook: dijalankan sekali sebelum semua test method di kelas yang extends BaseTest
    @BeforeClass
    public void beforeClass() {
        System.out.println("=== BEFORE CLASS: Starting test suite (once) ===");
    }

    // Hook: dijalankan sebelum setiap test method (fresh browser tiap test)
    @BeforeMethod
    public void setUp() {
        System.out.println("-> BEFORE METHOD: start browser");
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    // Hook: dijalankan setelah setiap test method
    @AfterMethod
    public void tearDown() {
        System.out.println("<- AFTER METHOD: close browser");
        if (driver != null) {
            driver.quit();
        }
    }

    // Hook: dijalankan sekali setelah semua test di class
    @AfterClass
    public void afterClass() {
        System.out.println("=== AFTER CLASS: All tests finished ===");
    }
}
