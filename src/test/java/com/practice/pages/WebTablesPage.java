package com.practice.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class WebTablesPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By addButton = By.xpath("//button[normalize-space()='Add']");
    private final By formPopup = By.cssSelector("#staticBackdropLive .modal-content");
    private final By firstNameInput = By.cssSelector("#staticBackdropLive #firstname");
    private final By lastNameInput = By.cssSelector("#staticBackdropLive #lastname");
    private final By emailInput = By.cssSelector("#staticBackdropLive #email");
    private final By ageInput = By.cssSelector("#staticBackdropLive #age");
    private final By salaryInput = By.cssSelector("#staticBackdropLive #salary");
    private final By departmentInput = By.cssSelector("#staticBackdropLive #deparment"); 
    private final By submitButton = By.cssSelector("#staticBackdropLive input[type='submit']");

    private final By tableRows = By.cssSelector("table.table tbody tr");
    private final By deleteButtons = By.cssSelector("table.table tbody a.delete-wrap");

    public WebTablesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("webtables.php"));
    }

    public void clickAdd() {
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(formPopup));
    }

    public void fillForm(String firstName, String lastName, String email,
                         String age, String salary, String department) {
        type(firstNameInput, firstName);
        type(lastNameInput, lastName);
        type(emailInput, email);
        type(ageInput, age);
        type(salaryInput, salary);
        type(departmentInput, department);
    }

    public void submit() {
        driver.findElement(submitButton).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(formPopup));
    }

    public void deleteAllRecords() {
        List<WebElement> buttons = driver.findElements(deleteButtons);
        while (!buttons.isEmpty()) {
            WebElement button = buttons.get(0);
            try {
                button.click();
            } catch (ElementNotInteractableException e) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
            }
            wait.until(ExpectedConditions.stalenessOf(button));
            buttons = driver.findElements(deleteButtons);
        }
    }

    public int getRowCount() {
        return driver.findElements(tableRows).size();
    }

    private void type(By locator, String text) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        field.clear();
        field.sendKeys(text);
    }
}
