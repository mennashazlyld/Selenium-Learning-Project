package com.practice.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AutoCompletePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By searchInput = By.id("tags");

    public AutoCompletePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("auto-complete.php"));
    }

    public void type(String text) {
        wait.until(ExpectedConditions.elementToBeClickable(searchInput)).sendKeys(text);
    }

    // The suggestion list is created by JavaScript after typing (with a short delay),
    // so wait for the option to become visible before clicking it
    public void selectSuggestion(String suggestion) {
        By option = By.xpath("//ul[contains(@class,'ui-autocomplete')]/li[normalize-space()='" + suggestion + "']");
        wait.until(ExpectedConditions.elementToBeClickable(option)).click();
    }

    public String getInputValue() {
        return driver.findElement(searchInput).getDomProperty("value");
    }
}
