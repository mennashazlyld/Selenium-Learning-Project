package com.practice.tests;

import com.practice.base.BaseTest;
import com.practice.pages.DynamicPropertiesPage;
import com.practice.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;


public class DynamicPropertiesTest extends BaseTest {

    @Test
    public void visibleAfterButtonAppears() {
        HomePage homePage = new HomePage(driver).open();
        DynamicPropertiesPage dynamicPropertiesPage = homePage.goToDynamicProperties();

        dynamicPropertiesPage.clickColorChange();

        Assert.assertTrue(dynamicPropertiesPage.waitForVisibleAfterButton(),
                "The 'Visible After 5 Seconds' button should be displayed");
    }
}
