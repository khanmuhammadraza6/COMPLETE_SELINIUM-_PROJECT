package com.testframeworkone.components;



import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AbstractComponent {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public AbstractComponent(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public WebElement waitForElementToBeVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForElementToBeClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void waitForElementToDisappear(By locator) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public void sendKeysWhenReady(By locator, String text) {
        WebElement el = waitForElementToBeVisible(locator);
        el.clear();
        el.sendKeys(text);
    }

    public void clickWhenReady(By locator) {
        WebElement el = waitForElementToBeClickable(locator);
        try {
            el.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
        }
    }

    public void fillIfEmpty(By locator, String text) {
        WebElement el = waitForElementToBeVisible(locator);
        String val = el.getAttribute("value");
        if (val == null || val.trim().isEmpty()) {
            el.clear();
            el.sendKeys(text);
        }
    }
}
