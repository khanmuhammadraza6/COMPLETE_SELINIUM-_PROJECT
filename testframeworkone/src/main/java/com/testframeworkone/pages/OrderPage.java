package com.testframeworkone.pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrderPage {

    WebDriver driver;

    public OrderPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = ".cartSection h3")
    List<WebElement> cartProducts;

    @FindBy(css = ".totalRow button")
    WebElement checkoutButton;

    @FindBy(css = "[placeholder='Select Country']")
    WebElement countryBox;

    @FindBy(css = ".action__submit")
    WebElement submitOrderBtn;

    By results = By.cssSelector(".ta-results");

    public boolean verifyProductDisplay(String productName) {
        return cartProducts.stream().anyMatch(product -> product.getText().equalsIgnoreCase(productName));
    }

    public void goToCheckout() {
        checkoutButton.click();
    }

    public void selectCountry(String countryName) {
        countryBox.sendKeys(countryName);
        driver.findElement(results).findElement(By.xpath("//span[text()='" + countryName + "']")).click();
    }

    public ConfirmationPage submitOrder() {
        submitOrderBtn.click();
        return new ConfirmationPage(driver);
    }
}
