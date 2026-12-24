package com.practice.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AlertsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // 3rd button on the page ("Click Me" next to "On button click, confirm box will appear")
    private final By confirmBoxButton = By.xpath("//label[normalize-space()='On button click, confirm box will appear']/following-sibling::button");
    private final By confirmResultMessage = By.id("desk");

    public AlertsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("alerts.php"));
    }

    public void clickConfirmBoxButton() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmBoxButton)).click();
    }

    // A JavaScript alert/confirm box is not part of the page, so it cannot be found with findElement.
    // Wait for it, switch to it, then accept (OK) or dismiss (Cancel).
    public void chooseOk() {
        wait.until(ExpectedConditions.alertIsPresent()).accept();
    }

    public void chooseCancel() {
        wait.until(ExpectedConditions.alertIsPresent()).dismiss();
    }

    public String getConfirmResultMessage() {
        return driver.findElement(confirmResultMessage).getText();
    }
}
