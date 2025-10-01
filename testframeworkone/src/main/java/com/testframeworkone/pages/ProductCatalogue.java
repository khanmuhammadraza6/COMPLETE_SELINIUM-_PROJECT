package com.testframeworkone.pages;



import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import com.testframeworkone.components.AbstractComponent;

public class ProductCatalogue extends AbstractComponent {

    private By products = By.cssSelector(".mb-3");
    private By addToCartBtnRelative = By.cssSelector(".card-body button:last-of-type");
    private By toastMsg = By.id("toast-container");
    private By cartHeader = By.cssSelector("[routerlink*='cart']");

    public ProductCatalogue(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    public List<WebElement> getProductList() {
        waitForElementToBeVisible(products);
        return driver.findElements(products);
    }

    public List<String> getProductNames() {
        return getProductList().stream()
                .map(p -> p.findElement(By.cssSelector("b")).getText())
                .collect(Collectors.toList());
    }

    public void addProductToCart(String productName) {
        Optional<WebElement> prod = getProductList().stream()
                .filter(p -> p.findElement(By.cssSelector("b")).getText().equalsIgnoreCase(productName))
                .findFirst();

        if (prod.isPresent()) {
            WebElement addBtn = prod.get().findElement(addToCartBtnRelative);
            try {
                addBtn.click();
            } catch (Exception e) {
                // fallback
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", addBtn);
            }
            waitForElementToBeVisible(toastMsg);
        } else {
            throw new RuntimeException("Product not found: " + productName);
        }
    }

    public CartPage goToCartPage() {
        clickWhenReady(cartHeader);
        return new CartPage(driver);
    }
}
