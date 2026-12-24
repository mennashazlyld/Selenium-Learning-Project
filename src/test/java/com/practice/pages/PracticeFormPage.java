package com.practice.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.nio.file.Path;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;


public class PracticeFormPage {

    private final WebDriver driver;

    private final By form = By.id("practiceForm");
    private final By nameInput = By.id("name");
    private final By emailInput = By.id("email");
    private final By mobileInput = By.id("mobile");
    private final By dateOfBirthInput = By.id("dob");
    private final By subjectsInput = By.id("subjects");
    private final By hobbyCheckboxes = By.xpath("//label[normalize-space()='Hobbies:']/following-sibling::div//input[@type='checkbox']");
    private final By pictureInput = By.cssSelector("input#picture[type='file']");
    private final By addressInput = By.cssSelector("textarea#picture");
    private final By stateSelect = By.id("state");
    private final By citySelect = By.id("city");

    public PracticeFormPage(WebDriver driver) {
        this.driver = driver;
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(form));
    }

    public void enterName(String name) {
        driver.findElement(nameInput).sendKeys(name);
    }

    public void enterEmail(String email) {
        driver.findElement(emailInput).sendKeys(email);
    }

    public void selectGender(String gender) {
        driver.findElement(By.xpath("//label[normalize-space()='" + gender + "']/preceding-sibling::input[@type='radio']")).click();
    }

    public void enterMobile(String mobile) {
        driver.findElement(mobileInput).sendKeys(mobile);
    }

    // The date field is the browser's built-in date picker. Its calendar popup is drawn by Chrome,
    // not by the web page, so Selenium cannot click a day inside it. We click the calendar icon,
    // close the popup with Escape, then click the month part of the field and type the date.
    public void chooseDateOfBirth(LocalDate date) {
        WebElement dateField = driver.findElement(dateOfBirthInput);
        int halfWidth = dateField.getRect().getWidth() / 2;

        // Offsets are measured from the centre of the field:
        // the calendar icon is at the right edge, the month ("mm") is at the left edge
        new Actions(driver).moveToElement(dateField, halfWidth - 15, 0).click().perform();
        new Actions(driver).sendKeys(Keys.ESCAPE).perform();

        // Chrome (English locale) expects month, day, year when typing into a date field
        new Actions(driver)
                .moveToElement(dateField, -halfWidth + 20, 0).click()
                .sendKeys(date.format(DateTimeFormatter.ofPattern("MMddyyyy")))
                .perform();
    }

    // The field's value is always in ISO format (yyyy-MM-dd), whatever the display format
    public String getDateOfBirthValue() {
        return driver.findElement(dateOfBirthInput).getDomProperty("value");
    }

    public void enterSubjects(String subjects) {
        driver.findElement(subjectsInput).sendKeys(subjects);
    }

    public void selectAllHobbies() {
        for (WebElement checkbox : driver.findElements(hobbyCheckboxes)) {
            if (!checkbox.isSelected()) {
                checkbox.click();
            }
        }
    }

    public boolean areAllHobbiesSelected() {
        List<WebElement> checkboxes = driver.findElements(hobbyCheckboxes);
        return !checkboxes.isEmpty() && checkboxes.stream().allMatch(WebElement::isSelected);
    }

    public void uploadPicture(Path picture) {
        driver.findElement(pictureInput).sendKeys(picture.toAbsolutePath().toString());
    }

    public String getPictureValue() {
        return driver.findElement(pictureInput).getDomProperty("value");
    }

    public void enterAddress(String address) {
        driver.findElement(addressInput).sendKeys(address);
    }

    public void selectState(String state) {
        new Select(driver.findElement(stateSelect)).selectByVisibleText(state);
    }

    public void selectCity(String city) {
        new Select(driver.findElement(citySelect)).selectByVisibleText(city);
    }

    public WebElement getForm() {
        return driver.findElement(form);
    }
}
