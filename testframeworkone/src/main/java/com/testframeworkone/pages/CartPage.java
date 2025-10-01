package com.testframeworkone.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Locators
    private By cartProducts = By.cssSelector("div.cartSection h3");
    private By checkoutBtn = By.cssSelector("li.totalRow button[type='button']");

    // Verify product in cart
    public boolean verifyProductDisplay(String productName) {
        List<WebElement> products = driver.findElements(cartProducts);
        return products.stream().anyMatch(p -> p.getText().equalsIgnoreCase(productName));
    }

    // Click checkout → goes to address/payment page
    public CheckoutPage goToCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutBtn)).click();
        return new CheckoutPage(driver);
    }
}
