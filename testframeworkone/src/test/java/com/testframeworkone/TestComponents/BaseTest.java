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
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.testframeworkone.pages.LandingPage;

public class BaseTest {

    public WebDriver driver;
    public LandingPage landingPage;

    @Parameters({"browser"})
    @BeforeMethod
    public void launchApplication(@Optional("chrome") String browser) {

        if (browser.equalsIgnoreCase("edge")) {
            System.setProperty("webdriver.edge.driver", "C:\\WebDrivers\\edgedriver_win64\\msedgedriver.exe");
            EdgeOptions eOpts = new EdgeOptions();
            if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
                eOpts.addArguments("--headless=new");
            }
            eOpts.addArguments("--start-maximized", "--remote-allow-origins=*");
            driver = new EdgeDriver(eOpts);

        } else { // Default Chrome
            ChromeOptions cOpts = new ChromeOptions();
            if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
                cOpts.addArguments("--headless=new");
            }
            cOpts.addArguments("--start-maximized", "--remote-allow-origins=*");
            driver = new ChromeDriver(cOpts);
        }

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

        String destinationPath = System.getProperty("user.dir") + "//reports//" + testcaseName + ".png";
        File file = new File(destinationPath);
        FileUtils.copyFile(source, file);

        return testcaseName + ".png";
    }
}
