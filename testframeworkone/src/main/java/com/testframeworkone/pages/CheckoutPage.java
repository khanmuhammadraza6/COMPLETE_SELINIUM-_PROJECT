package com.testframeworkone.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage { 
    WebDriver driver;
    WebDriverWait wait;

    // Country + Place Order
    By country = By.cssSelector("input[placeholder='Select Country']");
    By countryOptions = By.cssSelector(".ta-results button");  // ✅ dropdown options
    By placeOrderBtn = By.cssSelector("a.action__submit");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // ✅ Select Country with dropdown
    public void selectCountry(String countryName) {
        WebElement countryInput = wait.until(ExpectedConditions.visibilityOfElementLocated(country));
        countryInput.sendKeys(countryName.substring(0, 3)); // e.g. "Pak"

        // wait for suggestions
        wait.until(ExpectedConditions.visibilityOfElementLocated(countryOptions));

        for (WebElement option : driver.findElements(countryOptions)) {
            if (option.getText().equalsIgnoreCase(countryName)) {
                option.click();
                break;
            }
        }
    }

    // ✅ Safe Click Place Order
    public ConfirmationPage placeOrder() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(placeOrderBtn));

        try {
            btn.click();  // normal click
        } catch (ElementClickInterceptedException e) {
            // agar overlay block kare to JS click
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        }

        return new ConfirmationPage(driver);
    }
}
