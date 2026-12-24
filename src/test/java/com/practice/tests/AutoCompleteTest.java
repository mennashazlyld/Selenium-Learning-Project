package com.practice.tests;

import com.practice.base.BaseTest;
import com.practice.pages.AutoCompletePage;
import com.practice.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AutoCompleteTest extends BaseTest {

    @Test
    public void typeAndSelectHaskell() {
        HomePage homePage = new HomePage(driver).open();
        AutoCompletePage autoCompletePage = homePage.goToAutoComplete();

        autoCompletePage.type("a");
        autoCompletePage.selectSuggestion("Haskell");

        Assert.assertEquals(autoCompletePage.getInputValue(), "Haskell");
    }
}
