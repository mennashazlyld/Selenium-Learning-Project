package com.practice.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FramesPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By firstIframe = By.xpath("//h1[normalize-space()='Frames']/following::iframe[1]");
    // Link inside the iframe; it opens the Selenium tutorial in a new tab
    private final By linkInsideIframe = By.xpath("//a[normalize-space()='Selenium Tutorial']");

    public FramesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("frames.php"));
    }

    // An iframe is a separate page inside this page, so findElement cannot see into it.
    // Switch into the frame, click the link, then switch back to the main page.
    public void clickLinkInFirstIframe() {
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(firstIframe));
        wait.until(ExpectedConditions.elementToBeClickable(linkInsideIframe)).click();
        driver.switchTo().defaultContent();
    }

    public OpenedPage switchToOpenedTab() {
        return new OpenedPage(driver);
    }
}
