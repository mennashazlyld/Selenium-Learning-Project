package com.practice.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.nio.file.Path;
import java.time.Duration;

public class UploadDownloadPage {

    private final WebDriver driver;

    private final By uploadInput = By.id("uploadFile");

    public UploadDownloadPage(WebDriver driver) {
        this.driver = driver;
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("upload-download.php"));
    }

    public void selectFileToUpload(Path file) {
        driver.findElement(uploadInput).sendKeys(file.toAbsolutePath().toString());
    }

    public String getSelectedFileName() {
        return driver.findElement(uploadInput).getDomProperty("value");
    }
}
