package com.testframeworkone.pages;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LandingPage {
    WebDriver driver;
    
    By emailField = By.id("userEmail");
    By passwordField = By.id("userPassword");
    By loginBtn = By.id("login");
    By errorMessage = By.cssSelector(".error-message"); // example, update if different
    private By toastContainer = By.id("toast-container");


    public LandingPage(WebDriver driver) {
        this.driver = driver;
    }

    public void loginApplication(String email, String password) {
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(passwordField).sendKeys(password);

        // Explicit wait for login button
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("login")));
loginBtn.click();
    }

    public String getErrorMessage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement toast = wait.until(ExpectedConditions.visibilityOfElementLocated(toastContainer));
        return toast.getText();
    }

    public void enterEmail(String email) {
        driver.findElement(By.id("userEmail")).sendKeys(email);
    }

    public void enterPassword(String password) {
        driver.findElement(By.id("userPassword")).sendKeys(password);
    }

    public void clickLogin() {
    driver.findElement(By.id("login")).click(); // old was #loginButton
}
}
