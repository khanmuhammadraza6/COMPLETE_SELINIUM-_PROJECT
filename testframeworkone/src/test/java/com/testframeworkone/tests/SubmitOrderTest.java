package com.testframeworkone.tests;

import com.testframeworkone.TestComponents.BaseTest;
import com.testframeworkone.pages.ProductCatalogue;
import com.testframeworkone.pages.CartPage;
import com.testframeworkone.pages.CheckoutPage;
import com.testframeworkone.pages.ConfirmationPage;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.Assert;

import java.util.HashMap;

public class SubmitOrderTest extends BaseTest {

    @DataProvider(name = "orderData")
    public Object[][] getData() {
        HashMap<String, String> map1 = new HashMap<>();
        map1.put("email", "raza12101@gmail.com");
        map1.put("password", "Raza@123");
        map1.put("product", "ZARA COAT 3");

        

        return new Object[][]{{map1}};
    }

    @Test(dataProvider = "orderData")
    public void submitOrder(HashMap<String, String> input) throws InterruptedException {
        // Login
        landingPage.loginApplication(input.get("email"), input.get("password"));

        // Product Catalogue
        ProductCatalogue productCatalogue = new ProductCatalogue(driver);
        productCatalogue.addProductToCart(input.get("product"));

        // Go to Cart
        CartPage cartPage = productCatalogue.goToCartPage();
        Assert.assertTrue(cartPage.verifyProductDisplay(input.get("product")),
                "Product not found in cart!");

        // ✅ Go to Checkout
        CheckoutPage checkoutPage = cartPage.goToCheckout();

        // ✅ Select Country
        checkoutPage.selectCountry("Pakistan");

        // ✅ Place Order
        ConfirmationPage confirmationPage = checkoutPage.placeOrder();

        // Assert confirmation
        String msg = confirmationPage.getConfirmationMessage();
        Assert.assertTrue(msg.contains("THANKYOU"), "Order not successful");
    }
}
