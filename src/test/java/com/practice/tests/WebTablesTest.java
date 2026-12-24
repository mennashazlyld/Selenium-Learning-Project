package com.practice.tests;

import com.practice.base.BaseTest;
import com.practice.pages.HomePage;
import com.practice.pages.WebTablesPage;
import com.practice.utils.ScreenshotUtil;
import org.testng.Assert;
import org.testng.annotations.Test;


/** Task104
1-	Go to https://www.tutorialspoint.com/selenium/practice/text-box.php
2-	From Side Navigation, select “Elements > Web Tables”
3-	Click on Add
4-	Fill the form
5-	Take a screenshot
6-	Click on Submit
7-	Then Delete All Records
8-	Assert that the Table is Empty
 */ 

public class WebTablesTest extends BaseTest {

    @Test
    public void addRecordThenDeleteAllRecordsLeavesTableEmpty() {
        HomePage homePage = new HomePage(driver).open();
        WebTablesPage webTablesPage = homePage.goToWebTables();

        webTablesPage.clickAdd();

        webTablesPage.fillForm(
                "Menna",
                "Shazly",
                "menna.shazly@example.com",
                "0028",
                "20000000000000000000",
                "Quality Control");

        ScreenshotUtil.take(driver, "web_tables_filled_form");

        webTablesPage.submit();
        webTablesPage.deleteAllRecords();

        Assert.assertEquals(webTablesPage.getRowCount(), 0, "Table should be empty after deleting all records");
    }
}
