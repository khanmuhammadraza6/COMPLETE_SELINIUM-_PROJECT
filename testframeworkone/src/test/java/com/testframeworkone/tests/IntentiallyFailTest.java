package com.testframeworkone.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.testframeworkone.TestComponents.BaseTest;
import com.testframeworkone.TestComponents.Retry;

public class IntentiallyFailTest extends BaseTest {
    @Test(retryAnalyzer = Retry.class)
    public void FailingTestExample() {
        driver.get("https://rahulshettyacademy.com/client");

        // Intentional check: Page title ko galat verify karenge
        String actualTitle = driver.getTitle();
        String expectedTitle = "ThisTitleWillNeverMatch";

        // Ye line fail karegi
        Assert.assertEquals(actualTitle, expectedTitle, "Title Mismatch - Intentional Fail");
    }
}
