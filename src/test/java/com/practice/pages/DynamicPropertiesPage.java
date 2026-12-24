package com.practice.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DynamicPropertiesPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By colorChangeButton = By.id("colorChange");
    private final By visibleAfterButton = By.id("visibleAfter");

    public DynamicPropertiesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("dynamic-prop.php"));
    }

    // Starts the page's 5-second timer that reveals the "Visible After 5 Seconds" button
    public void clickColorChange() {
        wait.until(ExpectedConditions.elementToBeClickable(colorChangeButton)).click();
    }

    // Explicit wait: returns as soon as the button is displayed (fails after 10 seconds if it never appears)
    public boolean waitForVisibleAfterButton() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(visibleAfterButton)).isDisplayed();
    }
}
