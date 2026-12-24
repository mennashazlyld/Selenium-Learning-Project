package com.practice.tests;

import com.practice.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;


public class BankingTest extends BaseTest {

    private static final String URL = "https://www.way2automation.com/protractor-angularjs-practice-website.html";

    private static final By CUSTOMER_LOGIN_BUTTON = By.xpath("//button[normalize-space()='Customer Login']");
    private static final By CUSTOMER_DROPDOWN = By.id("userSelect");
    private static final By LOGIN_BUTTON = By.xpath("//button[@type='submit' and normalize-space()='Login']");
    private static final By ACCOUNT_DROPDOWN = By.id("accountSelect");
    private static final By BALANCE = By.xpath("//div[contains(@class,'center') and contains(.,'Balance')]/strong[2]");

    private static final By DEPOSIT_TAB = By.cssSelector("button[ng-click='deposit()']");
    private static final By WITHDRAWL_TAB = By.cssSelector("button[ng-click='withdrawl()']");
    private static final By TRANSACTIONS_TAB = By.cssSelector("button[ng-click='transactions()']");

    private static final By AMOUNT_INPUT = By.cssSelector("input[ng-model='amount']");
    private static final By SUBMIT_BUTTON = By.cssSelector("form button[type='submit']");
    private static final By TRANSACTION_ROWS = By.cssSelector("table tbody tr");

    @Test
    public void depositWithdrawAndCheckTransactions() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get(URL);

        // Customer Login -> first customer in the dropdown -> Login
        wait.until(ExpectedConditions.elementToBeClickable(CUSTOMER_LOGIN_BUTTON)).click();
        new Select(wait.until(ExpectedConditions.elementToBeClickable(CUSTOMER_DROPDOWN))).selectByIndex(1); // index 0 is "---Your Name---"
        wait.until(ExpectedConditions.elementToBeClickable(LOGIN_BUTTON)).click();

        // Second account: 1002
        new Select(wait.until(ExpectedConditions.elementToBeClickable(ACCOUNT_DROPDOWN))).selectByVisibleText("1002");

        // Deposit 1000
        submitAmount(wait, DEPOSIT_TAB, "Amount to be Deposited", "1000");
        Assert.assertTrue(wait.until(ExpectedConditions.textToBe(BALANCE, "1000")), "Balance should be 1000 after deposit");

        // Withdraw 100
        submitAmount(wait, WITHDRAWL_TAB, "Amount to be Withdrawn", "100");
        Assert.assertTrue(wait.until(ExpectedConditions.textToBe(BALANCE, "900")), "Balance should be 900 after withdrawal");

        // Transactions: the deposit and the withdrawal
        wait.until(ExpectedConditions.elementToBeClickable(TRANSACTIONS_TAB)).click();
        Assert.assertEquals(wait.until(ExpectedConditions.numberOfElementsToBe(TRANSACTION_ROWS, 2)).size(), 2,
                "Two transactions should be displayed");
    }

    // Opens the Deposit/Withdrawl tab, waits for ITS form (the label text), then types the amount and submits.
    // Waiting for the label matters: right after the click, the previous tab's form can still be on the page.
    private void submitAmount(WebDriverWait wait, By tab, String formLabel, String amount) {
        wait.until(ExpectedConditions.elementToBeClickable(tab)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[contains(.,'" + formLabel + "')]")));
        wait.until(ExpectedConditions.elementToBeClickable(AMOUNT_INPUT)).sendKeys(amount);
        driver.findElement(SUBMIT_BUTTON).click();
    }
}
