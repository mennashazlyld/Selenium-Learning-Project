package com.practice.tests;

import com.practice.base.BaseTest;
import com.practice.pages.DatePickerPage;
import com.practice.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.LocalDateTime;


public class DatePickerTest extends BaseTest {

    // Each row runs the test once: {date and time to select, value the field should show}
    @DataProvider(name = "dates")
    public Object[][] dates() {
        return new Object[][]{
                {LocalDateTime.of(2023, 5, 14, 15, 0), "2023-05-14 15:00"},   // the task: 14 May 2023, 3:00 pm
                {LocalDateTime.of(2000, 1, 1, 0, 5), "2000-01-01 00:05"},     // midnight -> 12 AM
                {LocalDateTime.of(2030, 12, 31, 12, 30), "2030-12-31 12:30"}, // noon -> 12 PM
                {LocalDateTime.of(1995, 2, 28, 9, 45), "1995-02-28 09:45"},
        };
    }

    @Test(dataProvider = "dates")
    public void selectDateAndTime(LocalDateTime dateTime, String expectedValue) {
        HomePage homePage = new HomePage(driver).open();
        DatePickerPage datePickerPage = homePage.goToDatePicker();

        datePickerPage.selectDateTime(dateTime);

        Assert.assertEquals(datePickerPage.getSelectedValue(), expectedValue);
    }
}
