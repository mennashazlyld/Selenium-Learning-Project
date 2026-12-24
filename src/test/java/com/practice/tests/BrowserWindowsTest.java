package com.practice.tests;

import com.practice.base.BaseTest;
import com.practice.pages.BrowserWindowsPage;
import com.practice.pages.OpenedPage;
import com.practice.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;



public class BrowserWindowsTest extends BaseTest {

    @Test
    public void newTabOpensWithNewTabText() {
        HomePage homePage = new HomePage(driver).open();
        BrowserWindowsPage browserWindowsPage = homePage.goToBrowserWindows();

        browserWindowsPage.clickNewTab();
        OpenedPage newTab = browserWindowsPage.switchToNewTab();

        Assert.assertTrue(newTab.containsText("New Tab"), "The new tab should contain 'New Tab'");
    }
}
