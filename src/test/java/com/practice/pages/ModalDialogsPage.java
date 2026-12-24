package com.practice.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Unlike a JavaScript alert, a modal dialog is ordinary HTML on the page (a Bootstrap modal),
 * so it is found with normal locators. It fades in and out, so we wait for it to appear and disappear.
 */
public class ModalDialogsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By smallModalButton = By.xpath("//button[normalize-space()='Small Modal']");
    private final By smallModal = By.id("exampleModalSm");
    private final By closeButton = By.xpath("//div[@id='exampleModalSm']//button[normalize-space()='Close']");

    public ModalDialogsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("modal-dialogs.php"));
    }

    public void openSmallModal() {
        wait.until(ExpectedConditions.elementToBeClickable(smallModalButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(smallModal));
    }

    public void clickClose() {
        wait.until(ExpectedConditions.elementToBeClickable(closeButton)).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(smallModal));
    }

    public boolean isModalDisplayed() {
        return driver.findElement(smallModal).isDisplayed();
    }
}
