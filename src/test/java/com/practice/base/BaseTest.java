package com.practice.base;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;


public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        // if (Boolean.getBoolean("headless")) {
        //     options.addArguments("--headless=new");
        // }
        // options.addArguments("--window-size=1366,768");
        
        // Continue as soon as the page's HTML is ready instead of waiting for every image and ad
        // to finish loading (heavy pages may never finish). Explicit waits handle the rest.
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);

        driver = new ChromeDriver(options);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
