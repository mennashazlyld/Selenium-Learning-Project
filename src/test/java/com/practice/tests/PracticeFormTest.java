package com.practice.tests;

import com.practice.base.BaseTest;
import com.practice.pages.PracticeFormPage;
import com.practice.pages.HomePage;
import com.practice.utils.ScreenshotUtil;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;


/** Task108
    1-	Go to https://www.tutorialspoint.com/selenium/practice/text-box.php
    2-	From Side Navigation, Expand "Forms" Then select “Practice Form”
    3-	Wait for the second button “Visible after 5 seconds” to be displayed
    4-	Assert that the button had appeared
 */

public class PracticeFormTest extends BaseTest {

    private static final Path PICTURE = Paths.get("src", "test", "resources", "upload-picture.png");

    @Test
    public void fillAllPracticeFormFields() {
        HomePage homePage = new HomePage(driver).open();
        PracticeFormPage practiceFormPage = homePage.goToPracticeForm();

        LocalDate dateOfBirth = LocalDate.now().minusMonths(2);

        practiceFormPage.enterName("John Doe");
        practiceFormPage.enterEmail("john.doe@example.com");
        practiceFormPage.selectGender("Male");
        practiceFormPage.enterMobile("0123456789");
        practiceFormPage.chooseDateOfBirth(dateOfBirth);
        practiceFormPage.enterSubjects("Computer Science");
        practiceFormPage.selectAllHobbies();
        practiceFormPage.uploadPicture(PICTURE);
        practiceFormPage.enterAddress("123 Test Street");
        practiceFormPage.selectState("NCR");
        practiceFormPage.selectCity("Agra");

        // The form is not submitted; capture the filled-in form instead
        ScreenshotUtil.take(driver, "practice_form_filled");

        Assert.assertEquals(practiceFormPage.getDateOfBirthValue(), dateOfBirth.toString(),
                "Date of Birth should be 2 months ago");
        Assert.assertTrue(practiceFormPage.areAllHobbiesSelected(), "All hobbies should be selected");
        Assert.assertTrue(practiceFormPage.getPictureValue().endsWith("upload-picture.png"),
                "The picture should be selected for upload");
    }
}
