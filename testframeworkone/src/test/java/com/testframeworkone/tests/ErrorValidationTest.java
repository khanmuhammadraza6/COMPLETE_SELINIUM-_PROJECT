package com.testframeworkone.tests;


import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.testframeworkone.pages.LandingPage;



public class ErrorValidationTest {

    WebDriver driver;
    LandingPage landingPage;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/client/#/auth/login");
        landingPage = new LandingPage(driver);
    }

    @Test
public void loginErrorValidation() {
    landingPage.enterEmail("wrong@example.com");
    landingPage.enterPassword("wrongpass");
    landingPage.clickLogin();

    String errorMsg = landingPage.getErrorMessage();
    Assert.assertEquals(errorMsg, "Incorrect email or password."); // jo actual message page pe hai
}

    @AfterClass
    public void teardown() {
        driver.quit();
    }
}
