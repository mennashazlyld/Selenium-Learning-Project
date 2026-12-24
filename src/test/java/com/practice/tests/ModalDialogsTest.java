package com.practice.tests;

import com.practice.base.BaseTest;
import com.practice.pages.ModalDialogsPage;
import com.practice.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;


/** Task109
    1-	Go to https://www.tutorialspoint.com/selenium/practice/text-box.php
    2-	From Side Navigation, select “Forms > Practice Form”
    3-	Fill all form fields such that:
    4-	In Date of Birth, click on the calendar icon, and choose a date in the past (2 months ago)
    5-	In Hobbies, select all values
    6-	In Picture, Upload a Picture
    7-	Take a Screenshot as the form is not submitting
 */

public class ModalDialogsTest extends BaseTest {

    @Test
    public void openAndCloseModal() {
        HomePage homePage = new HomePage(driver).open();
        ModalDialogsPage modalDialogsPage = homePage.goToModalDialogs();

        modalDialogsPage.openSmallModal();
        Assert.assertTrue(modalDialogsPage.isModalDisplayed(), "The modal should be open");

        modalDialogsPage.clickClose();
        Assert.assertFalse(modalDialogsPage.isModalDisplayed(), "The modal should be closed");
    }
}
