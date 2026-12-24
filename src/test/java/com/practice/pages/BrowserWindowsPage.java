package com.practice.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BrowserWindowsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By newTabButton = By.xpath("//button[normalize-space()='New Tab']");

    public BrowserWindowsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("browser-windows.php"));
    }

    public void clickNewTab() {
        wait.until(ExpectedConditions.elementToBeClickable(newTabButton)).click();
    }

    public OpenedPage switchToNewTab() {
        return new OpenedPage(driver);
    }
}
