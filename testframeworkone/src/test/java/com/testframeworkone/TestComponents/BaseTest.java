package com.testframeworkone.TestComponents;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.testframeworkone.pages.LandingPage;

public class BaseTest {

    public WebDriver driver;
    public LandingPage landingPage;

    @BeforeMethod
    public void launchApplication() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://rahulshettyacademy.com/client/#/auth/login"); 
        landingPage = new LandingPage(driver);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // Screenshot capture
    public String getScreenshot(String testcaseName, WebDriver driver) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);

        // Absolute path (file saved in reports folder)
        String destinationPath = System.getProperty("user.dir") + "//reports//" + testcaseName + ".png";
        File file = new File(destinationPath);
        FileUtils.copyFile(source, file);

        // Return only relative path for ExtentReports
        return testcaseName + ".png";
    }
}
