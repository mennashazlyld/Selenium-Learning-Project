package com.practice.tests;

import com.practice.base.BaseTest;
import com.practice.pages.AlertsPage;
import com.practice.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AlertsTest extends BaseTest {

    @Test
    public void confirmBoxShowsOkThenCancelMessage() {
        HomePage homePage = new HomePage(driver).open();
        AlertsPage alertsPage = homePage.goToAlerts();

        alertsPage.clickConfirmBoxButton();
        alertsPage.chooseOk();
        // The site writes "pressed" with a lowercase p
        Assert.assertEquals(alertsPage.getConfirmResultMessage(), "You pressed OK!");

        alertsPage.clickConfirmBoxButton();
        alertsPage.chooseCancel();
        Assert.assertEquals(alertsPage.getConfirmResultMessage(), "You pressed Cancel!");
    }
}
