package com.testframeworkone.pages;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.testframeworkone.components.AbstractComponent;

public class ConfirmationPage extends AbstractComponent {

    private By confirmationMsg = By.cssSelector(".hero-primary");

    public ConfirmationPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    public String getConfirmationMessage() {
        return waitForElementToBeVisible(confirmationMsg).getText();
    }
}
