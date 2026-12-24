package com.practice.tests;

import com.practice.base.BaseTest;
import com.practice.pages.FramesPage;
import com.practice.pages.OpenedPage;
import com.practice.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

/** Task110
    1-	Go to https://www.tutorialspoint.com/selenium/practice/text-box.php
    2-	From Side Navigation, select “Alerts, Frames & Windows > Browser Windows”
    3-	Click on “New Tab”
    4-	Go to the opened tab
    5-	Assert that the page contains “New Tab”
 */

public class FramesTest extends BaseTest {

    @Test
    public void linkInFirstIframeOpensPageWithLogin() {
        HomePage homePage = new HomePage(driver).open();
        FramesPage framesPage = homePage.goToFrames();

        framesPage.clickLinkInFirstIframe();
        OpenedPage openedPage = framesPage.switchToOpenedTab();

        Assert.assertTrue(openedPage.containsText("Login"), "The opened page should contain 'Login'");
    }
}
