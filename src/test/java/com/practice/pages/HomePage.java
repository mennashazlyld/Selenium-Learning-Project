package com.practice.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    private static final String URL = "https://www.tutorialspoint.com/selenium/practice/text-box.php";

    private final WebDriver driver;
    private final WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public HomePage open() {
        driver.get(URL);
        return this;
    }

    public WebTablesPage goToWebTables() {
        clickSideNavLink("Web Tables");
        return new WebTablesPage(driver);
    }

    public UploadDownloadPage goToUploadAndDownload() {
        clickSideNavLink("Upload and Download");
        return new UploadDownloadPage(driver);
    }

    public DynamicPropertiesPage goToDynamicProperties() {
        clickSideNavLink("Dynamic Properties");
        return new DynamicPropertiesPage(driver);
    }

    public PracticeFormPage goToPracticeForm() {
        expandSideNavSection("Forms");
        clickSideNavLink("Practice Form");
        return new PracticeFormPage(driver);
    }

    public BrowserWindowsPage goToBrowserWindows() {
        expandSideNavSection("Alerts, Frames & Windows");
        clickSideNavLink("Browser Windows");
        return new BrowserWindowsPage(driver);
    }

    public AlertsPage goToAlerts() {
        expandSideNavSection("Alerts, Frames & Windows");
        clickSideNavLink("Alerts");
        return new AlertsPage(driver);
    }

    public FramesPage goToFrames() {
        expandSideNavSection("Alerts, Frames & Windows");
        clickSideNavLink("Frames");
        return new FramesPage(driver);
    }

    public ModalDialogsPage goToModalDialogs() {
        expandSideNavSection("Alerts, Frames & Windows");
        clickSideNavLink("Modal Dialogs");
        return new ModalDialogsPage(driver);
    }

    public AutoCompletePage goToAutoComplete() {
        expandSideNavSection("Widgets");
        clickSideNavLink("Auto Complete");
        return new AutoCompletePage(driver);
    }

    public DatePickerPage goToDatePicker() {
        expandSideNavSection("Widgets");
        clickSideNavLink("Date Picker");
        return new DatePickerPage(driver);
    }

    // Opens a collapsed section of the side navigation (Elements is already open on this page)
    private void expandSideNavSection(String sectionName) {
        By section = By.xpath("//button[contains(@class,'accordion-button') and normalize-space()='" + sectionName + "']");
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(section));
        // The site scrolls smoothly (animated), so a normal click can land while the page is still moving.
        // Scroll the button to the middle of the screen instantly first.
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', behavior: 'instant'});", button);
        button.click();
    }

    // Waits until the link is clickable, which also covers the section's expand animation
    private void clickSideNavLink(String linkText) {
        By link = By.xpath("//div[contains(@class,'accordion-body')]//a[normalize-space()='" + linkText + "']");
        wait.until(ExpectedConditions.elementToBeClickable(link)).click();
    }
}
