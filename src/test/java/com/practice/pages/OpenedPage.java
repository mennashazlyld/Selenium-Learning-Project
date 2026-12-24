package com.practice.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

// A page that a link opened in a new tab
public class OpenedPage {

    private final WebDriverWait wait;

    private final By pageBody = By.tagName("body");

    // Selenium keeps controlling the original tab until told to switch,
    // so wait for the second tab and switch to the one that is not the current tab
    public OpenedPage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        String originalTab = driver.getWindowHandle();
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        for (String tab : driver.getWindowHandles()) {
            if (!tab.equals(originalTab)) {
                driver.switchTo().window(tab);
                break;
            }
        }
    }

    // Waits for the text, because parts of a page can be added by JavaScript after it loads
    public boolean containsText(String text) {
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(pageBody, text));
    }
}
