package com.practice.tests;

import com.practice.base.BaseTest;
import com.practice.pages.HomePage;
import com.practice.pages.UploadDownloadPage;
import com.practice.utils.ScreenshotUtil;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.nio.file.Path;
import java.nio.file.Paths;

/** Task107
    1-	Go to https://www.tutorialspoint.com/selenium/practice/text-box.php
    2-	From Side Navigation, select “Elements > Upload and Download”
    3-	Browse a file on your computer to be selected for upload
    4-	Take a screenshot
 */

public class UploadDownloadTest extends BaseTest {

    private static final Path FILE_TO_UPLOAD = Paths.get("src", "test", "resources", "upload-sample.txt");

    @Test
    public void selectFileForUpload() {
        HomePage homePage = new HomePage(driver).open();
        UploadDownloadPage uploadDownloadPage = homePage.goToUploadAndDownload();

        uploadDownloadPage.selectFileToUpload(FILE_TO_UPLOAD);

        ScreenshotUtil.take(driver, "upload_file_selected");

        Assert.assertTrue(uploadDownloadPage.getSelectedFileName().endsWith("upload-sample.txt"),
                "The file should be selected in the upload field");
    }
}
