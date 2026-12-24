package com.practice.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * The date fields use "flatpickr", a JavaScript calendar. Clicking a field opens a calendar
 * popup (div.flatpickr-calendar.open) with a month dropdown, a year box, the days of the month,
 * and hour / minute / AM-PM controls. All locators below are searched inside that open calendar.
 */
public class DatePickerPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By dateTimeInput = By.id("datetimepicker2"); // "Select Date and Time"
    private final By openCalendar = By.cssSelector(".flatpickr-calendar.open");
    private final By monthDropdown = By.cssSelector(".flatpickr-monthDropdown-months");
    private final By yearInput = By.cssSelector("input.cur-year");
    private final By hourInput = By.cssSelector("input.flatpickr-hour");
    private final By minuteInput = By.cssSelector("input.flatpickr-minute");
    private final By amPmToggle = By.cssSelector(".flatpickr-am-pm");

    // flatpickr labels each day like "May 14, 2023"
    private static final DateTimeFormatter DAY_LABEL = DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.ENGLISH);

    public DatePickerPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("date-picker.php"));
    }

    /**
     * Dynamic method: selects any date and time, e.g. LocalDateTime.of(2023, 5, 14, 15, 0)
     * for "14th of May 2023, 3:00 pm".
     */
    public void selectDateTime(LocalDateTime dateTime) {
        wait.until(ExpectedConditions.elementToBeClickable(dateTimeInput)).click();
        WebElement calendar = wait.until(ExpectedConditions.visibilityOfElementLocated(openCalendar));

        selectYear(calendar, dateTime.getYear());
        selectMonth(calendar, dateTime.getMonthValue());
        selectDay(calendar, dateTime);
        selectTime(calendar, dateTime.getHour(), dateTime.getMinute());

        // Close the calendar
        driver.findElement(dateTimeInput).sendKeys(Keys.ESCAPE);
    }

    public String getSelectedValue() {
        return driver.findElement(dateTimeInput).getDomProperty("value");
    }

    private void selectYear(WebElement calendar, int year) {
        WebElement yearBox = calendar.findElement(yearInput);
        yearBox.sendKeys(Keys.chord(Keys.CONTROL, "a"), String.valueOf(year));
    }

    private void selectMonth(WebElement calendar, int month) {
        // The dropdown lists January..December, so index = month - 1
        new Select(calendar.findElement(monthDropdown)).selectByIndex(month - 1);
    }

    private void selectDay(WebElement calendar, LocalDateTime dateTime) {
        // The aria-label is unique, so this never clicks a greyed-out day from the previous/next month
        By day = By.cssSelector(".flatpickr-day[aria-label='" + dateTime.format(DAY_LABEL) + "']");
        calendar.findElement(day).click();
    }

    private void selectTime(WebElement calendar, int hour24, int minute) {
        // The calendar uses a 12-hour clock: 0 -> 12 AM, 13 -> 1 PM, etc.
        int hour12 = hour24 % 12 == 0 ? 12 : hour24 % 12;
        String amPm = hour24 < 12 ? "AM" : "PM";

        typeNumber(calendar.findElement(hourInput), hour12);
        typeNumber(calendar.findElement(minuteInput), minute);

        WebElement toggle = calendar.findElement(amPmToggle);
        if (!toggle.getText().equalsIgnoreCase(amPm)) {
            toggle.click();
        }
    }

    // Replace the number and press Tab so flatpickr picks up the new value
    private void typeNumber(WebElement field, int value) {
        field.sendKeys(Keys.chord(Keys.CONTROL, "a"), String.valueOf(value), Keys.TAB);
    }
}
